package ma.enset.tp19.gateway.configuration;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration des routes statiques pour la Gateway
 * Cette classe définit les routes manuellement (approche statique)
 * Alternative à la configuration dynamique via DiscoveryClientRouteDefinitionLocator
 */
@Configuration
public class ConfigurationRoutesStatiques {
    
    /**
     * Bean définissant les routes statiques vers les microservices
     * Cette configuration routing permet d'accéder aux services via des chemins prédéfinis
     * 
     * @param constructeur Le builder fourni par Spring Cloud Gateway
     * @return RouteLocator configuré avec les routes
     */
    @Bean
    public RouteLocator routesPersonnalisees(RouteLocatorBuilder constructeur) {
        return constructeur.routes()
                // Route vers le microservice CLIENT
                // Accès via: http://localhost:8888/clients/**
                .route("route-clients", predicat -> predicat
                        .path("/clients/**")
                        .uri("lb://SERVICE-CLIENT"))
                
                // Route vers le microservice VOITURE
                // Accès via: http://localhost:8888/voitures/**
                .route("route-voitures", predicat -> predicat
                        .path("/voitures/**")
                        .uri("lb://SERVICE-VOITURE"))
                
                .build();
    }
}
