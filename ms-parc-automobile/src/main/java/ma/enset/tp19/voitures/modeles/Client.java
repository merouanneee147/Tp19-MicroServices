package ma.enset.tp19.voitures.modeles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modèle représentant un Client (reçu depuis le microservice CLIENT)
 * Cette classe n'est PAS une entité JPA, juste un DTO pour recevoir les données
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    
    private Long identifiant;
    private String nomComplet;
    private Float agePersonne;
    private String adressePostale;
    private String emailContact;
}
