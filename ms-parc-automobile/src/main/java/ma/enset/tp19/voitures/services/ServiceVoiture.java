package ma.enset.tp19.voitures.services;

import ma.enset.tp19.voitures.clients.ClientServiceProxy;
import ma.enset.tp19.voitures.entites.Voiture;
import ma.enset.tp19.voitures.modeles.Client;
import ma.enset.tp19.voitures.repositories.DaoVoiture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion du parc automobile
 * Intègre la communication avec le service CLIENT via Feign
 */
@Service
@Transactional
public class ServiceVoiture {
    
    // Injection du DAO avec un nom personnalisé
    @Autowired
    private DaoVoiture daoVoiture;
    
    // Injection du client Feign pour communiquer avec SERVICE-CLIENT
    @Autowired
    private ClientServiceProxy clientProxy;
    
    /**
     * Récupère toutes les voitures
     * @return Liste de toutes les voitures
     */
    public List<Voiture> listerToutesLesVoitures() {
        return daoVoiture.findAll();
    }
    
    /**
     * Récupère une voiture par son ID et enrichit avec les données du propriétaire
     * Cette méthode utilise Feign pour récupérer les informations du client
     * 
     * @param id L'identifiant de la voiture
     * @return Optional contenant la voiture avec son propriétaire
     */
    public Optional<Voiture> obtenirVoitureAvecProprietaire(Long id) {
        Optional<Voiture> voitureOpt = daoVoiture.findById(id);
        
        // Si la voiture existe, on récupère son propriétaire via Feign
        voitureOpt.ifPresent(vehicule -> {
            try {
                // Appel au microservice CLIENT via Feign
                Client donneesProprietaire = clientProxy.recupererClientParId(
                    vehicule.getIdentifiantProprietaire()
                );
                
                // Assignation du propriétaire au champ @Transient
                vehicule.setProprietaire(donneesProprietaire);
                
                System.out.println("✅ Données propriétaire récupérées via Feign pour la voiture ID: " + id);
            } catch (Exception e) {
                System.err.println("⚠️ Erreur lors de la récupération du propriétaire: " + e.getMessage());
                // Le propriétaire reste null si le service est indisponible
            }
        });
        
        return voitureOpt;
    }
    
    /**
     * Récupère toutes les voitures d'un propriétaire
     * @param idProprietaire L'identifiant du propriétaire
     * @return Liste des voitures du propriétaire
     */
    public List<Voiture> obtenirVoituresParProprietaire(Long idProprietaire) {
        return daoVoiture.findByIdentifiantProprietaire(idProprietaire);
    }
    
    /**
     * Enregistre une nouvelle voiture
     * Vérifie que l'immatriculation n'existe pas déjà
     * 
     * @param voiture La voiture à enregistrer
     * @return La voiture enregistrée
     * @throws RuntimeException si l'immatriculation existe déjà
     */
    public Voiture enregistrerVoiture(Voiture voiture) {
        // Vérification de l'unicité de l'immatriculation
        Voiture existante = daoVoiture.findByImmatriculation(voiture.getImmatriculation());
        if (existante != null) {
            throw new RuntimeException("⚠️ Une voiture avec cette immatriculation existe déjà!");
        }
        
        // Vérification que le propriétaire existe (via Feign)
        try {
            Client proprietaire = clientProxy.recupererClientParId(voiture.getIdentifiantProprietaire());
            if (proprietaire == null) {
                throw new RuntimeException("❌ Le propriétaire avec l'ID " + 
                    voiture.getIdentifiantProprietaire() + " n'existe pas!");
            }
        } catch (Exception e) {
            throw new RuntimeException("❌ Impossible de vérifier l'existence du propriétaire: " + e.getMessage());
        }
        
        return daoVoiture.save(voiture);
    }
    
    /**
     * Supprime une voiture
     * @param id L'identifiant de la voiture à supprimer
     * @throws RuntimeException si la voiture n'existe pas
     */
    public void supprimerVoiture(Long id) {
        if (!daoVoiture.existsById(id)) {
            throw new RuntimeException("❌ Voiture introuvable avec l'ID: " + id);
        }
        daoVoiture.deleteById(id);
    }
}
