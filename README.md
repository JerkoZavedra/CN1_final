# Sistema de Alertas Médicas en Tiempo Real — DSY2206

Monitoreo de pacientes críticos con streaming de señales vitales (Kafka), notificaciones
discretas (RabbitMQ), persistencia en Oracle, autenticación institucional (Azure AD) y un
frontend Angular con diseño hospitalario.

## Arquitectura

```
Angular (4200)
   │  Azure AD (MSAL)
   ▼
API Gateway (8080)  ── Spring Cloud Gateway, "API Manager" ──
   ▼
BFF (8085)  ── Spring Security (JWT/Azure AD) + JPA/Oracle ──
   │  persiste Paciente / SignosVitales / Alerta
   │  POST /api/vital-signs
   ▼
kafka-producer (8082) ──► topic "vital-signs" ──► kafka-consumer (8083)
                                                       │  evalua umbrales clinicos
                                                       │  POST /internal/alertas (BFF)
                                                       │  POST /api/notificaciones
                                                       ▼
                                          notification-service (8084)
                                                       │  RabbitMQ (exchange topic)
                                                       ▼
                                    colas: notificaciones.medico / notificaciones.enfermeria / auditoria
```

`kafka-consumer` también publica en `processed-vital-signs` (siempre) y `critical-alerts`
(solo severidad ROJO), visibles en Kafka UI (`localhost:8090`).

Los endpoints `/internal/**` del BFF y los endpoints propios de `kafka-producer`,
`kafka-consumer` y `notification-service` **no están ruteados por el API Gateway**: solo
son alcanzables dentro de la red de Docker. El frontend únicamente habla con el Gateway.

## Proyectos

| Carpeta | Rol |
|---|---|
| `angular18-azuread-main` | Frontend Angular 18 + Material, autenticación MSAL |
| `api-gateway` | Spring Cloud Gateway — API Manager, rutea `/api/**` al BFF |
| `cn-sec-backend-main` | BFF — Spring Security + JPA/Oracle, lógica de negocio |
| `kafka-producer-main` | Publica signos vitales en el topic `vital-signs` |
| `kafka-consumer-main` | Evalúa umbrales clínicos y genera alertas |
| `notification-service` | Notificaciones discretas vía RabbitMQ (ex `consumidor-productor-main`) |
| `kafka/` | Infraestructura Kafka (2 brokers + ZooKeeper + Kafka UI), sin modificar |

`consumer-main` fue retirado: su misma función la cubre `notification-service`, que partió
de `consumidor-productor-main` porque era la base que sí compilaba y arrancaba.

## Cómo levantar todo

```bash
cp .env.example .env   # opcional, valores por defecto ya sirven para desarrollo local
docker compose up -d --build
```

Requiere Docker Compose v2.20+ (usa `include`). Con versiones más antiguas:

```bash
docker compose -f kafka/docker-compose.yml -f docker-compose.yml up -d --build
```

Frontend (fuera de Docker, apunta al Gateway en `localhost:8080`):

```bash
cd angular18-azuread-main
npm install
npm start
```

## Puertos

| Servicio | Puerto |
|---|---|
| Angular (dev) | 4200 |
| API Gateway | 8080 |
| BFF | 8085 |
| kafka-producer | 8082 |
| kafka-consumer | 8083 |
| notification-service | 8084 |
| Kafka UI | 8090 |
| Kafka brokers (external) | 29092 / 39092 |
| RabbitMQ (AMQP / management) | 5672 / 15672 |
| Oracle | 1521 |

## Autenticación: cómo valida el BFF el token

El frontend usa `authority: common` (login con cualquier cuenta Microsoft) porque no hay
un App Registration institucional propio con un scope de API expuesto. Esto tuvo dos
consecuencias que hubo que resolver:

1. **El BFF no puede exigir un tenant fijo** (`issuer-uri` unico): cada cuenta que inicia
   sesión pertenece a un tenant distinto. `SecurityConfig` usa un
   `JwtIssuerAuthenticationManagerResolver` que lee el emisor real de cada token y arma
   el `JwtDecoder` (JWKS) para ese tenant especifico al vuelo, en vez de fijarlo en
   `application.properties`. Acepta emisores en formato v1 (`sts.windows.net/...`) y v2
   (`login.microsoftonline.com/.../v2.0`).
2. **El frontend envía el ID token, no el access token de Microsoft Graph.** Microsoft no
   garantiza que un access token emitido para Graph pueda ser validado por un tercero (la
   firma puede no verificar contra el JWKS público del tenant); el ID token sí está pensado
   para eso. Ver `angular18-azuread-main/src/app/interceptor/id-token.interceptor.ts`.

## Pendiente para un despliegue real (no cubierto por este trabajo de integración)

- **Azure AD**: el frontend usa el `clientId`/tenant público de ejemplo de Microsoft
  (`environment.dev.ts`). Para un despliegue real hay que crear un App Registration propio,
  exponer un scope de API dedicado, y pasar a validar tanto issuer como audiencia (hoy el
  BFF confía en cualquier tenant de Azure AD, valido para demo pero no para producción).
- El seed de pacientes (`DataSeeder`) es solo para demo/presentación.
