package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Représente une séance avec sa date, son heure de début, le film et le cinéma concernés.
 *
 * <p>Une séance correspond obligatoirement à un film ET à un cinéma</p>
 *
 * <p>Si on supprime un cinéma, les séances le concernant sont automatiquement supprimées</p>
 *
 * <p>Attributs :</p>
 * <ul>
 *     <li>{@link #date} — Date de la séance</li>
 *     <li>{@link #startTime} — Heure de début de la séance</li>
 *     <li>{@link #movie} — Film qui sera diffusé pendant la séance</li>
 *     <li>{@link #movie} — Cinéma où se déroule la séance</li>
 * </ul>
 */
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DateTimeFormat(pattern = "dd/MM/yyyy")
    @NotNull(message = "La date est obligatoire")
    private LocalDate date;

    @DateTimeFormat(pattern = "HH:mm")
    @NotNull(message = "L'heure de départ est obligatoire")
    private LocalTime startTime;

    //Film
    @ManyToOne
    @NotNull(message = "Le film est obligatoire")
    private Movie movie;      //plusieurs sessions sont liés à un seul film

    //Cinéma
    @ManyToOne
    @NotNull(message = "Le cinéma est obligatoire")
    private Cinema cinema;    //plusieurs sessions sont liés à un seul cinéma

}
