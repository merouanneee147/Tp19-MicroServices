package ma.enset.tp19.clients.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité représentant un client automobile
 * Stocke les informations personnelles du propriétaire de véhicules
 */
@Entity
@Table(name = "proprietaires")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identifiant;
    
    @Column(nullable = false, length = 100)
    private String nomComplet;
    
    @Column(nullable = false)
    private Float agePersonne;
    
    @Column(length = 150)
    private String adressePostale;
    
    @Column(unique = true, length = 100)
    private String emailContact;
}
