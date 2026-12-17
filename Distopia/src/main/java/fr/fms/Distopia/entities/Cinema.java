package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Collection;

/**
 * Représente un cinéma avec son nom, son adresse et sa ville.
 *
 * <p>Un cinéma correspond obligatoirement à une ville</p>
 *
 * <p>On ne peut pas supprimer une ville qui contient au moins un cinéma</p>
 *
 * <p>Attributs :</p>
 * <ul>
 *     <li>{@link #name} — nom du cinéma</li>
 *     <li>{@link #address} — adresse du cinéma</li>
 *     <li>{@link #city} — ville ou est localisé le cinéma</li>
 * </ul>
 */

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class Cinema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères")
    private String name;

    private String address;

    @NotNull(message = "La ville est obligatoire")
    @ManyToOne
    private City city;      //plusieurs cinémas sont liés à une seule ville

    //Ces lignes pour dire que si on supprime un cinéma, les séances liées à ce cinéma seront également supprimées
    @ToString.Exclude
    @OneToMany(
            mappedBy = "cinema",
            cascade = CascadeType.ALL
    )
    private Collection<Session> listSessions;
}
