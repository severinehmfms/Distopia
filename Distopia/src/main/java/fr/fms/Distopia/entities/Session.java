package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalTime;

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
