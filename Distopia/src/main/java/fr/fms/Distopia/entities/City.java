package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import lombok.*;

import javax.management.ConstructorParameters;
import java.util.Collection;

@Entity
@AllArgsConstructor
@NoArgsConstructor
//@RequiredArgsConstructor

@ToString
@Getter
@Setter
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ToString.Exclude
    @OneToMany(mappedBy = "city")
    private Collection<Cinema> cinemas;   //Une ville est liée à plusieurs cinémas
}
