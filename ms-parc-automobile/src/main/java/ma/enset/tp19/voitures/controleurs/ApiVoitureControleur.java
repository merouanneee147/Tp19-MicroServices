package ma.enset.tp19.voitures.controleurs;

import ma.enset.tp19.voitures.entites.Voiture;
import ma.enset.tp19.voitures.services.ServiceVoiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Contrôleur REST pour la gestion du parc automobile
 * Expose les endpoints avec des noms de méthodes personnalisés
 */
@RestController
@RequestMapping("/voitures")
public class ApiVoitureControleur {
    
    @Autowired
    private ServiceVoiture serviceVoiture;
    
    /**
     * Récupère toutes les voitures
     * GET /voitures
     * @return Liste de toutes les voitures
     */
    @GetMapping
    public ResponseEntity<List<Voiture>> listerToutesLesVoitures() {
        try {
            List<Voiture> vehicules = serviceVoiture.listerToutesLesVoitures();
            return ResponseEntity.ok(vehicules);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Récupère une voiture avec les informations de son propriétaire
     * GET /voitures/{id}
     * 
     * POINT CLÉ : Cette méthode démontre l'utilisation de Feign
     * La voiture retournée contient l'objet Client complet dans le champ @Transient
     * 
     * @param id L'identifiant de la voiture
     * @return La voiture avec son propriétaire ou erreur 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirVoitureAvecProprietaire(@PathVariable Long id) {
        try {
            return serviceVoiture.obtenirVoitureAvecProprietaire(id)
                .map(voiture -> {
                    Map<String, Object> reponse = new HashMap<>();
                    reponse.put("success", true);
                    reponse.put("message", "✅ Voiture trouvée avec les données du propriétaire");
                    reponse.put("voiture", voiture);
                    return ResponseEntity.ok(reponse);
                })
                .orElseGet(() -> {
                    Map<String, String> erreur = new HashMap<>();
                    erreur.put("message", "❌ Aucune voiture trouvée avec l'ID: " + id);
                    erreur.put("code", "VOITURE_NON_TROUVEE");
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
                });
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", "⚠️ Erreur lors de la récupération de la voiture");
            erreur.put("details", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
        }
    }
    
    /**
     * Récupère les voitures d'un propriétaire
     * GET /voitures/proprietaire/{idProprietaire}
     * @param idProprietaire L'identifiant du propriétaire
     * @return Liste des voitures du propriétaire
     */
    @GetMapping("/proprietaire/{idProprietaire}")
    public ResponseEntity<?> listerVoituresParProprietaire(@PathVariable Long idProprietaire) {
        try {
            List<Voiture> vehicules = serviceVoiture.obtenirVoituresParProprietaire(idProprietaire);
            Map<String, Object> reponse = new HashMap<>();
            reponse.put("proprietaire_id", idProprietaire);
            reponse.put("nombre_voitures", vehicules.size());
            reponse.put("voitures", vehicules);
            return ResponseEntity.ok(reponse);
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", "⚠️ Erreur lors de la recherche des voitures");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
        }
    }
    
    /**
     * Crée une nouvelle voiture
     * POST /voitures
     * @param nouvelleVoiture Les données de la voiture
     * @return La voiture créée
     */
    @PostMapping
    public ResponseEntity<?> creerNouvelleVoiture(@RequestBody Voiture nouvelleVoiture) {
        try {
            Voiture voitureCree = serviceVoiture.enregistrerVoiture(nouvelleVoiture);
            Map<String, Object> reponse = new HashMap<>();
            reponse.put("message", "✅ Voiture enregistrée avec succès");
            reponse.put("voiture", voitureCree);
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
     * Supprime une voiture
     * DELETE /voitures/{id}
     * @param id L'identifiant de la voiture à supprimer
     * @return Message de confirmation
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerVoiture(@PathVariable Long id) {
        try {
            serviceVoiture.supprimerVoiture(id);
            Map<String, String> reponse = new HashMap<>();
            reponse.put("message", "✅ Voiture supprimée avec succès");
            reponse.put("id", id.toString());
            return ResponseEntity.ok(reponse);
        } catch (RuntimeException e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", e.getMessage());
            erreur.put("code", "SUPPRESSION_IMPOSSIBLE");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erreur);
        } catch (Exception e) {
            Map<String, String> erreur = new HashMap<>();
            erreur.put("message", "⚠️ Erreur serveur");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erreur);
        }
    }
}
