export const environment = {
  production: false,
  // API Manager (Spring Cloud Gateway). El gateway rutea /api/** hacia el BFF.
  apiBaseUrl: 'http://localhost:8080/api',
  msalConfig: {
    auth: {
      clientId: '8de9cc42-5655-4afd-9a40-ff19c4ae18c3',
      authority: 'https://login.microsoftonline.com/common',
    },
  },
  apiConfig: {
    scopes: ['User.Read'],
    uri: 'https://graph.microsoft.com/v1.0/me',
  },
};
