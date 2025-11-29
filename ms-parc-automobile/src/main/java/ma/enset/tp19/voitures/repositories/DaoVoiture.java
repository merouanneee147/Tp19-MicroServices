package ma.enset.tp19.voitures.repositories;

import ma.enset.tp19.voitures.entites.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour la gestion des voitures
 * Nom personnalisé : DaoVoiture au lieu de VoitureRepository
 */
@Repository
public interface DaoVoiture extends JpaRepository<Voiture, Long> {
    
    /**
     * Trouve toutes les voitures d'un propriétaire donné
     * @param idProprietaire L'identifiant du propriétaire
     * @return Liste des voitures du propriétaire
     */
    List<Voiture> findByIdentifiantProprietaire(Long idProprietaire);
    
    /**
     * Trouve une voiture par son immatriculation
     * @param immatriculation L'immatriculation à rechercher
     * @return La voiture trouvée ou null
     */
    Voiture findByImmatriculation(String immatriculation);
}
