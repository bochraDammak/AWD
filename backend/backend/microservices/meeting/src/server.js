const app = require('./app');
const { Eureka } = require('eureka-js-client');

const PORT = parseInt(process.env.PORT, 10) || 8083;

// Configuration du client Eureka pour le microservice MEETING
const eurekaClient = new Eureka({
  instance: {
    app: 'MEETING',
    instanceId: `localhost:meeting:${PORT}`,
    hostName: 'localhost',
    ipAddr: '127.0.0.1',
    statusPageUrl: `http://localhost:${PORT}/info`,
    healthCheckUrl: `http://localhost:${PORT}/health`,
    port: {
      '$': PORT,
      '@enabled': 'true',
    },
    vipAddress: 'MEETING',
    dataCenterInfo: {
      '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
      name: 'MyOwn',
    },
  },
  eureka: {
    host: 'localhost',
    port: 8761,
    servicePath: '/eureka/apps/',
  },
});

app.listen(PORT, () => {
  console.log(`meeting microservice running on http://localhost:${PORT}`);
  console.log(`Swagger UI: http://localhost:${PORT}/swagger-ui`);

  // Enregistrement automatique auprès du serveur Eureka
  eurekaClient.start((error) => {
    if (error) {
      console.error('Erreur lors de l\'enregistrement auprès d\'Eureka:', error);
    } else {
      console.log(`Service MEETING (port ${PORT}) enregistré auprès d'Eureka avec succès !`);
    }
  });
});

// Arrêt propre du client Eureka lors de la fermeture de l'application
function handleShutdown() {
  eurekaClient.stop((error) => {
    if (error) {
      console.error('Erreur lors de l\'arrêt du client Eureka:', error);
    } else {
      console.log('Client Eureka arrêté proprement.');
    }
    process.exit();
  });
}

process.on('SIGINT', handleShutdown);
process.on('SIGTERM', handleShutdown);
