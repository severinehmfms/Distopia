package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import lombok.*;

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

    private LocalDate date;
    private LocalTime startTime;

    //Film
    @ManyToOne
    private Movie movie;      //plusieurs sessions sont liés à un seul film

    //Cinéma
    @ManyToOne
    private Cinema cinema;    //plusieurs sessions sont liés à un seul cinéma

}
