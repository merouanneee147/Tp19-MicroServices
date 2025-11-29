package ma.enset.tp19.voitures.clients;

import ma.enset.tp19.voitures.modeles.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client Feign pour communiquer avec le microservice CLIENT
 * 
 * IMPORTANT - Annotation @FeignClient:
 * - name : Le nom du service enregistré dans Eureka (SERVICE-CLIENT)
 * - Feign va automatiquement découvrir l'URL du service via Eureka
 * - Le load balancing est géré automatiquement par Ribbon/LoadBalancer
 * 
 * Cette interface permet d'appeler les endpoints du service CLIENT
 * comme si c'était des méthodes locales (abstraction de l'appel HTTP)
 */
@FeignClient(name = "SERVICE-CLIENT")
public interface ClientServiceProxy {
    
    /**
     * Récupère un client par son identifiant
     * Appelle l'endpoint: GET http://SERVICE-CLIENT/clients/{id}
     * 
     * @param idClient L'identifiant du client à récupérer
     * @return Les données du client ou null si non trouvé
     */
    @GetMapping("/clients/{id}")
    Client recupererClientParId(@PathVariable("id") Long idClient);
}
