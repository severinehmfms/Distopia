package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Collection;

/**
 * Représente un film avec son nom
 *
 * <p>Attributs :</p>
 * <ul>
 *     <li>{@link #name} — nom du film</li>
 * </ul>
 */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    //Ces lignes pour dire que si on supprime un film, les séances liées à ce cinéma NE SERONT PAS supprimées
    @ToString.Exclude
    @OneToMany(
            mappedBy = "movie"
    )
    private Collection<Session> listSessions;
}
