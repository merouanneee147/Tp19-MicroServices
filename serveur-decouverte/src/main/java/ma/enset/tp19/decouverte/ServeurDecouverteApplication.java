package ma.enset.tp19.decouverte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Classe principale du serveur de découverte Eureka
 * Ce serveur centralise l'enregistrement de tous les microservices
 * @author TP19 - Architecture Microservices
 */
@SpringBootApplication
// Annotation pour activer le serveur Eureka
@EnableEurekaServer
public class ServeurDecouverteApplication {

    /**
     * Point d'entrée de l'application
     * Lance le serveur Eureka sur le port 8761
     */
    public static void main(String[] args) {
        SpringApplication.run(ServeurDecouverteApplication.class, args);
        System.out.println("✅ Serveur Eureka démarré avec succès sur http://localhost:8761");
    }
}
