package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import javax.management.ConstructorParameters;
import java.util.Collection;

@Entity
@AllArgsConstructor
@NoArgsConstructor

/**
 * Représente une ville avec son nom
 * <p>On ne peut pas supprimer une ville qui contient au moins un cinéma</p>
 *
 * <p>Attributs :</p>
 * <ul>
 *     <li>{@link #name} — nom de la ville</li>
 * </ul>
 */

@ToString
@Getter
@Setter
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    private String name;

    @ToString.Exclude
    @OneToMany(mappedBy = "city")
    private Collection<Cinema> cinemas;   //Une ville est liée à plusieurs cinémas
}
