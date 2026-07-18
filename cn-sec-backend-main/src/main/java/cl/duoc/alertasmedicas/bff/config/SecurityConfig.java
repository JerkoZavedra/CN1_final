package cl.duoc.alertasmedicas.bff.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManagerResolver;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.oauth2.server.resource.authentication.JwtIssuerAuthenticationManagerResolver;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * El CORS para el navegador lo maneja unicamente el API Gateway (unico punto de
 * entrada publico). Si el BFF tambien agrega su propio header Access-Control-Allow-Origin,
 * la respuesta que cruza ambas capas termina con el header duplicado y el navegador
 * la rechaza, aunque el valor sea el mismo en ambas.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

	// Azure AD emite tokens con el issuer en formato v2.0 (login.microsoftonline.com/.../v2.0)
	// o formato v1.0 (sts.windows.net/.../), segun el recurso solicitado. MSAL pidiendo el
	// scope "User.Read" de Microsoft Graph normalmente devuelve el formato v1.0, aunque el
	// login haya sido por el endpoint v2.0 - por eso aceptamos ambos.
	private static final Pattern V2_ISSUER = Pattern.compile("^https://login\\.microsoftonline\\.com/([0-9a-fA-F-]{36})/v2\\.0$");
	private static final Pattern V1_ISSUER = Pattern.compile("^https://sts\\.windows\\.net/([0-9a-fA-F-]{36})/$");

	// Cachea un AuthenticationManager (con su JwtDecoder/JWKS) por cada tenant ya visto,
	// para no repetir la resolucion de claves en cada request.
	private final Map<String, AuthenticationManager> authenticationManagers = new ConcurrentHashMap<>();

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http, AuthenticationManagerResolver<HttpServletRequest> resolver) throws Exception {
		// Sin .cors(...) a proposito: el BFF no agrega headers CORS propios,
		// eso lo resuelve exclusivamente el API Gateway (ver comentario de la clase).
		//
		// Sin CSRF y con sesion STATELESS: es una API REST pura autenticada con Bearer
		// token, no con cookies/sesion. CSRF protege flujos basados en cookies; con Bearer
		// token no aplica, y ademas rompia las llamadas servidor-a-servidor (kafka-consumer
		// llamando a /internal/alertas), que nunca tienen un token CSRF valido porque no
		// arrastran cookies de sesion entre llamadas.
		http.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(authorize -> authorize
						.requestMatchers("/api/health", "/internal/**").permitAll()
						.anyRequest().authenticated())
				.oauth2ResourceServer(oauth2 -> oauth2.authenticationManagerResolver(resolver));
		return http.build();
	}

	/**
	 * Lee el issuer real de CADA token entrante y, si pertenece a un tenant valido de
	 * Azure AD (v1 o v2), construye el JwtDecoder apuntando directamente al JWKS de ESE
	 * tenant especifico (no un endpoint generico como "common", que no siempre trae la
	 * clave correcta y provoca "Invalid signature"). Patron recomendado por Spring
	 * Security para resource servers multi-tenant.
	 */
	@Bean
	public AuthenticationManagerResolver<HttpServletRequest> authenticationManagerResolver() {
		AuthenticationManagerResolver<String> byIssuer = issuer -> {
			String tenantId = extractTenantId(issuer);
			if (tenantId == null) {
				throw new InvalidBearerTokenException("Emisor no confiable: " + issuer);
			}
			return authenticationManagers.computeIfAbsent(issuer, unused -> buildAuthenticationManager(tenantId));
		};
		return new JwtIssuerAuthenticationManagerResolver(byIssuer);
	}

	private static String extractTenantId(String issuer) {
		if (issuer == null) {
			return null;
		}
		Matcher v2 = V2_ISSUER.matcher(issuer);
		if (v2.matches()) {
			return v2.group(1);
		}
		Matcher v1 = V1_ISSUER.matcher(issuer);
		if (v1.matches()) {
			return v1.group(1);
		}
		return null;
	}

	private AuthenticationManager buildAuthenticationManager(String tenantId) {
		String jwkSetUri = "https://login.microsoftonline.com/" + tenantId + "/discovery/v2.0/keys";
		JwtDecoder decoder = NimbusJwtDecoder.withJwkSetUri(jwkSetUri).build();
		JwtAuthenticationProvider provider = new JwtAuthenticationProvider(decoder);
		return provider::authenticate;
	}
}
