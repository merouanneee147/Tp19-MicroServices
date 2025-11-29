package ma.enset.tp19.clients.controleurs;

import ma.enset.tp19.clients.entites.Client;
import ma.enset.tp19.clients.services.ServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Contrôleur REST pour la gestion des clients
 * Expose les endpoints API avec des noms de méthodes personnalisés
 */
@RestController
@RequestMapping("/clients")
public class ApiClientControleur {
    
    // Injection du service avec autowiring
    @Autowired
    private ServiceClient serviceClient;
    
    /**
     * Endpoint pour récupérer tous les clients
     * GET /clients
     * @return Liste de tous les clients
     */
    @GetMapping
    public ResponseEntity<List<Client>> chercherTousLesClients() {
        try {
            List<Client> listeClients = serviceClient.obtenirTousLesClients();
            return ResponseEntity.ok(listeClients);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Endpoint pour récupérer un client par son ID
     * GET /clients/{id}
     * @param id L'identifiant du client
     * @return Le client trouvé ou erreur 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> chercherClientParIdentifiant(@PathVariable Long id) {
        try {
            return serviceClient.obtenirClientParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> {
                    Map<String, String> erreur = new HashMap<>();
                    erreur.put("message", "❌ Aucun client trouvé avec l'identifiant: " + id);
                    erreur.put("code", "CLIENT_NON_TROUVE");
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
                });
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", "⚠️ Erreur lors de la recherche du client");
            erreur.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
        }
    }
    
    /**
     * Endpoint pour créer un nouveau client
     * POST /clients
     * @param nouveauClient Les données du client à créer
     * @return Le client créé avec code 201
     */
    @PostMapping
    public ResponseEntity<?> creerNouveauClient(@RequestBody Client nouveauClient) {
        try {
            Client clientCree = serviceClient.enregistrerClient(nouveauClient);
            Map<String, Object> reponse = new HashMap<>();
            reponse.put("message", "✅ Client créé avec succès");
            reponse.put("client", clientCree);
            return ResponseEntity.status(HttpStatus.CREATED).body(reponse);
        } catch (RuntimeException e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", e.getMessage());
            erreur.put("code", "CREATION_IMPOSSIBLE");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erreur);
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", "⚠️ Erreur serveur lors de la création");
            erreur.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
        }
    }
    
    /**
     * Endpoint pour mettre à jour un client existant
     * PUT /clients/{id}
     * @param id L'identifiant du client à modifier
     * @param clientModifie Les nouvelles données
     * @return Le client mis à jour
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualiserClient(@PathVariable Long id, @RequestBody Client clientModifie) {
        try {
            Client clientMaj = serviceClient.modifierClient(id, clientModifie);
            Map<String, Object> reponse = new HashMap<>();
            reponse.put("message", "✅ Client modifié avec succès");
            reponse.put("client", clientMaj);
            return ResponseEntity.ok(reponse);
        } catch (RuntimeException e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", e.getMessage());
            erreur.put("code", "MODIFICATION_IMPOSSIBLE");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", "⚠️ Erreur serveur lors de la modification");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
        }
    }
    
    /**
     * Endpoint pour supprimer un client
     * DELETE /clients/{id}
     * @param id L'identifiant du client à supprimer
     * @return Message de confirmation
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> effacerClient(@PathVariable Long id) {
        try {
            serviceClient.supprimerClient(id);
            Map<String, String> reponse = new HashMap<>();
            reponse.put("message", "✅ Client supprimé avec succès");
            reponse.put("id", id.toString());
            return ResponseEntity.ok(reponse);
        } catch (RuntimeException e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", e.getMessage());
            erreur.put("code", "SUPPRESSION_IMPOSSIBLE");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", "⚠️ Erreur serveur lors de la suppression");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
        }
    }
}
