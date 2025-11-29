package ma.enset.tp19.voitures.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.tp19.voitures.modeles.Client;

/**
 * Entité représentant une Voiture dans le parc automobile
 * Chaque voiture est associée à un client via son identifiant
 */
@Entity
@Table(name = "parc_vehicules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;
    
    @Column(nullable = false, length = 50)
    private String marqueVehicule;
    
    @Column(nullable = false, length = 20)
    private String immatriculation;
    
    @Column(nullable = false, length = 50)
    private String modeleVehicule;
    
    @Column(nullable = false)
    private Long identifiantProprietaire;
    
    /**
     * Champ transient : ne sera pas persisté en base de données
     * Utilisé pour stocker les informations du client récupérées via Feign
     * Ce champ sera rempli dynamiquement lors de la récupération d'une voiture
     */
    @Transient
    private Client proprietaire;
}
