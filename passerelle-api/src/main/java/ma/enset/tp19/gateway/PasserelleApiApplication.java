package ma.enset.tp19.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Classe principale de la passerelle API (Gateway)
 * Point d'entrée unique pour tous les microservices
 * 
 * Rôle de la Gateway:
 * - Routage des requêtes vers les bons microservices
 * - Load balancing automatique
 * - Point d'accès centralisé pour les clients
 * 
 * @author TP19 - Microservices Gateway
 */
@SpringBootApplication
// Active la découverte de services via Eureka
@EnableDiscoveryClient
public class PasserelleApiApplication {

    /**
     * Point d'entrée de l'application Gateway
     */
    public static void main(String[] args) {
        SpringApplication.run(PasserelleApiApplication.class, args);
        System.out.println("🚀 ========================================");
        System.out.println("✅ Gateway démarrée sur http://localhost:8888");
        System.out.println("🚀 ========================================");
        System.out.println("");
        System.out.println("📋 ROUTES STATIQUES disponibles:");
        System.out.println("   🔹 http://localhost:8888/clients/**");
        System.out.println("   🔹 http://localhost:8888/voitures/**");
        System.out.println("");
        System.out.println("📋 ROUTES DYNAMIQUES (via Eureka):");
        System.out.println("   🔹 http://localhost:8888/SERVICE-CLIENT/**");
        System.out.println("   🔹 http://localhost:8888/SERVICE-VOITURE/**");
        System.out.println("");
        System.out.println("💡 Exemples de test:");
        System.out.println("   GET http://localhost:8888/SERVICE-CLIENT/clients");
        System.out.println("   GET http://localhost:8888/SERVICE-VOITURE/voitures");
        System.out.println("🚀 ========================================");
    }
}
