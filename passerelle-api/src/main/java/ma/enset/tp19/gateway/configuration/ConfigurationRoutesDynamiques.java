package ma.enset.tp19.gateway.configuration;

import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration des routes dynamiques via Eureka
 * Cette approche permet un routage automatique basé sur les noms de services enregistrés
 * 
 * IMPORTANT : Cette configuration remplace les routes statiques
 * Les routes sont créées automatiquement depuis le registre Eureka
 */
@Configuration
public class ConfigurationRoutesDynamiques {
    
    /**
     * Bean pour activer le routage dynamique via Eureka Discovery
     * 
     * Cette méthode crée un localisateur de routes qui interroge Eureka
     * pour découvrir automatiquement tous les services enregistrés
     * 
     * Avantages:
     * - Pas besoin de définir manuellement chaque route
     * - Les nouveaux services sont automatiquement routables
     * - Utilise le load balancing automatique (lb://)
     * 
     * Accès aux services via: http://localhost:8888/NOM-DU-SERVICE/endpoint
     * Exemple: http://localhost:8888/SERVICE-CLIENT/clients
     * 
     * @param clientDecouverte Le client pour interroger Eureka
     * @param proprietesLocalisateur Les propriétés de configuration
     * @return DiscoveryClientRouteDefinitionLocator configuré
     */
    @Bean
    public DiscoveryClientRouteDefinitionLocator localisateurRoutesDynamique(
            ReactiveDiscoveryClient clientDecouverte,
            DiscoveryLocatorProperties proprietesLocalisateur) {
        
        return new DiscoveryClientRouteDefinitionLocator(
                clientDecouverte, 
                proprietesLocalisateur
        );
    }
}
