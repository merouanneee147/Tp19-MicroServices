package ma.enset.tp19.clients.services;

import ma.enset.tp19.clients.entites.Client;
import ma.enset.tp19.clients.repositories.RepoClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des clients
 * Contient la logique métier avec des noms de méthodes personnalisés
 */
@Service
@Transactional
public class ServiceClient {
    
    // Injection du repository avec un nom personnalisé
    @Autowired
    private RepoClient repoClient;
    
    /**
     * Récupère tous les clients enregistrés
     * @return Liste de tous les clients
     */
    public List<Client> obtenirTousLesClients() {
        return repoClient.findAll();
    }
    
    /**
     * Récupère un client par son identifiant
     * @param id L'identifiant du client
     * @return Optional contenant le client si trouvé
     */
    public Optional<Client> obtenirClientParId(Long id) {
        return repoClient.findById(id);
    }
    
    /**
     * Enregistre un nouveau client
     * Vérifie que l'email n'existe pas déjà
     * @param client Le client à enregistrer
     * @return Le client enregistré
     * @throws RuntimeException si l'email existe déjà
     */
    public Client enregistrerClient(Client client) {
        // Vérification personnalisée de l'unicité de l'email
        if (client.getEmailContact() != null && 
            repoClient.existsByEmailContact(client.getEmailContact())) {
            throw new RuntimeException("⚠️ Un client avec cet email existe déjà !");
        }
        return repoClient.save(client);
    }
    
    /**
     * Met à jour un client existant
     * @param id L'identifiant du client à mettre à jour
     * @param clientModifie Les données modifications du client
     * @return Le client mis à jour
     * @throws RuntimeException si le client n'existe pas
     */
    public Client modifierClient(Long id, Client clientModifie) {
        return repoClient.findById(id)
            .map(clientExistant -> {
                clientExistant.setNomComplet(clientModifie.getNomComplet());
                clientExistant.setAgePersonne(clientModifie.getAgePersonne());
                clientExistant.setAdressePostale(clientModifie.getAdressePostale());
                clientExistant.setEmailContact(clientModifie.getEmailContact());
                return repoClient.save(clientExistant);
            })
            .orElseThrow(() -> new RuntimeException("❌ Client introuvable avec l'ID: " + id));
    }
    
    /**
     * Supprime un client par son identifiant
     * @param id L'identifiant du client à supprimer
     * @throws RuntimeException si le client n'existe pas
     */
    public void supprimerClient(Long id) {
        if (!repoClient.existsById(id)) {
            throw new RuntimeException("❌ Impossible de supprimer : Client introuvable avec l'ID: " + id);
        }
        repoClient.deleteById(id);
    }
}
