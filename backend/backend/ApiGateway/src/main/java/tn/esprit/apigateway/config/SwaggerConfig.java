package tn.esprit.apigateway.config;

import org.springdoc.core.properties.AbstractSwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.HashSet;
import java.util.Set;

// Partie 4 : Portail Swagger unifié accessible via la Gateway- Agrège la documentation de tous les microservices

@Configuration
public class SwaggerConfig {

    @Primary
    @Bean
    public SwaggerUiConfigProperties swaggerUiConfigProperties() {
        SwaggerUiConfigProperties swaggerUiConfigProperties = new SwaggerUiConfigProperties();

        Set<AbstractSwaggerUiConfigProperties.SwaggerUrl> urls = new HashSet<>();

        AbstractSwaggerUiConfigProperties.SwaggerUrl candidatUrl = new AbstractSwaggerUiConfigProperties.SwaggerUrl();
        candidatUrl.setName("Candidat");
        candidatUrl.setUrl("/candidat/v3/api-docs");
        urls.add(candidatUrl);

        AbstractSwaggerUiConfigProperties.SwaggerUrl jobUrl = new AbstractSwaggerUiConfigProperties.SwaggerUrl();
        jobUrl.setName("Job");
        jobUrl.setUrl("/jobs/v3/api-docs");
        urls.add(jobUrl);

        swaggerUiConfigProperties.setUrls(urls);
        return swaggerUiConfigProperties;
    }
}
