package ma.enset.tp19.voitures;

import ma.enset.tp19.voitures.entites.Voiture;
import ma.enset.tp19.voitures.repositories.DaoVoiture;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/**
 * Classe principale du microservice de gestion du parc automobile
 * 
 * Annotations importantes:
 * - @EnableDiscoveryClient : Active l'enregistrement auprès d'Eureka
 * - @EnableFeignClients : Active les clients Feign pour la communication inter-services
 * 
 * @author TP19 - Microservices avec OpenFeign
 */
@SpringBootApplication
@EnableDiscoveryClient
// IMPORTANT: Active OpenFeign pour communiquer avec les autres microservices
@EnableFeignClients
public class MsParcAutomobileApplication {

    /**
     * Point d'entrée de l'application
     */
    public static void main(String[] args) {
        SpringApplication.run(MsParcAutomobileApplication.class, args);
        System.out.println("✅ Microservice VOITURE démarré sur le port 8089");
        System.out.println("🚗 OpenFeign activé pour communiquer avec SERVICE-CLIENT");
        System.out.println("");
        System.out.println("📋 Endpoints disponibles:");
        System.out.println("   - GET    http://localhost:8089/voitures");
        System.out.println("   - GET    http://localhost:8089/voitures/{id}  (avec propriétaire via Feign)");
        System.out.println("   - GET    http://localhost:8089/voitures/proprietaire/{idProprietaire}");
        System.out.println("   - POST   http://localhost:8089/voitures");
        System.out.println("   - DELETE http://localhost:8089/voitures/{id}");
    }
    
    /**
     * Initialisation de données de test au démarrage
     * Les voitures sont associées aux clients créés dans le service CLIENT
     */
    @Bean
    CommandLineRunner initialiserDonneesVoitures(DaoVoiture daoVoiture) {
        return args -> {
            // Création de voitures de test
            // Correspondant aux IDs des clients : 1, 2, 3, 4
            daoVoiture.save(new Voiture(null, "Mercedes", "12345-A-67", "Classe C", 1L, null));
            daoVoiture.save(new Voiture(null, "Renault", "98765-B-12", "Clio", 2L, null));
            daoVoiture.save(new Voiture(null, "BMW", "55555-D-88", "Série 3", 3L, null));
            daoVoiture.save(new Voiture(null, "Dacia", "77777-C-22", "Sandero", 2L, null));
            daoVoiture.save(new Voiture(null, "Peugeot", "11111-E-99", "208", 4L, null));
            daoVoiture.save(new Voiture(null, "Audi", "33333-F-44", "A4", 1L, null));
            
            System.out.println("✅ Données de test chargées : " + daoVoiture.count() + " voitures créées");
            System.out.println("🔗 Les voitures sont liées aux clients via identifiantProprietaire");
        };
    }
}
