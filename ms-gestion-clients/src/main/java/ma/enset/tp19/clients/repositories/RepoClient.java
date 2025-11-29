package ma.enset.tp19.clients.repositories;

import ma.enset.tp19.clients.entites.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository pour la gestion des clients
 * DAO personnalisé avec des noms de méthodes refactorisés
 */
@Repository
public interface RepoClient extends JpaRepository<Client, Long> {
    
    /**
     * Recherche un client par son email
     * @param email L'email à rechercher
     * @return Optional contenant le client si trouvé
     */
    Optional<Client> findByEmailContact(String email);
    
    /**
     * Vérifie si un client existe avec cet email
     * @param email L'email à vérifier
     * @return true si existe, false sinon
     */
    boolean existsByEmailContact(String email);
}
