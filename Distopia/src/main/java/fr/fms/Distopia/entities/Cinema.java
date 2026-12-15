package fr.fms.Distopia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Collection;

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
    //Enfin normalement lol. TODO A tester à la fin.
    @ToString.Exclude
    @OneToMany(
            mappedBy = "cinema",
            cascade = CascadeType.ALL
    )
    private Collection<Session> listSessions;
}
