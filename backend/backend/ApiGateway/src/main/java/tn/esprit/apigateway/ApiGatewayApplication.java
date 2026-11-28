package tn.esprit.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Bean;
import tn.esprit.apigateway.config.CandidatLoadBalancerConfig;

// Partie 3 - Question 3 : algo Random appliqué uniquement au service CANDIDAT
@LoadBalancerClient(name = "CANDIDAT", configuration = CandidatLoadBalancerConfig.class)
@EnableDiscoveryClient
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

    // PARTIE 2 - Config STATIQUE (Methode 1) - URI hardcodees

    // @Bean
    // public RouteLocator gatewayRoutesStatic(RouteLocatorBuilder builder) {
    // return builder.routes()
    // .route("Candidat", r -> r.path("/candidat/**")
    // .uri("http://localhost:8090"))
    // .route("Job", r -> r.path("/jobs/**")
    // .uri("http://localhost:8082"))
    // .build();
    // }

    // PARTIE 3 - Config DYNAMIQUE
    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("Candidat", r -> r.path("/candidat/**")
                        .uri("lb://CANDIDAT"))
                .route("Job", r -> r.path("/jobs/**")
                        .uri("lb://JOB"))
                .build();
    }
}
