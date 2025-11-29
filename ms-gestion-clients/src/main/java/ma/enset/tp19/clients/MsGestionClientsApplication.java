package ma.enset.tp19.clients;

import ma.enset.tp19.clients.entites.Client;
import ma.enset.tp19.clients.repositories.RepoClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

/**
 * Classe principale du microservice de gestion des clients
 * S'enregistre automatiquement auprès d'Eureka
 * @author TP19 - Microservices
 */
@SpringBootApplication
// Activation du client de découverte Eureka
@EnableDiscoveryClient
public class MsGestionClientsApplication {

    /**
     * Point d'entrée de l'application
     */
    public static void main(String[] args) {
        SpringApplication.run(MsGestionClientsApplication.class, args);
        System.out.println("✅ Microservice CLIENT démarré sur le port 8088");
        System.out.println("📋 Endpoints disponibles:");
        System.out.println("   - GET    http://localhost:8088/clients");
        System.out.println("   - GET    http://localhost:8088/clients/{id}");
        System.out.println("   - POST   http://localhost:8088/clients");
        System.out.println("   - PUT    http://localhost:8088/clients/{id}");
        System.out.println("   - DELETE http://localhost:8088/clients/{id}");
    }
    
    /**
     * Initialisation de données de test au démarrage
     * Crée quelques clients en base pour les tests
     */
    @Bean
    CommandLineRunner demarrageDonneesTest(RepoClient repoClient) {
        return args -> {
            // Insertion de clients de test avec des données variées
            repoClient.save(new Client(null, "Ahmed Benjelloun", 35.0f, "15 Rue Hassan II, Casablanca", "ahmed.ben@email.ma"));
            repoClient.save(new Client(null, "Fatima Zahra El Amrani", 28.0f, "Boulevard Zerktouni, Rabat", "fatima.za@email.ma"));
            repoClient.save(new Client(null, "Youssef Tazi", 42.0f, "Avenue Mohammed V, Marrakech", "youssef.t@email.ma"));
            repoClient.save(new Client(null, "Salma Idrissi", 31.0f, "Quartier Gauthier, Casablanca", "salma.idrissi@email.ma"));
            
            System.out.println("✅ Données de test chargées : " + repoClient.count() + " clients créés");
        };
    }
}
