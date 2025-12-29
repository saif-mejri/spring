package com.example.bi1test.Domains;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
public class Reservation {
    @Id
    private String idReservation;
    private LocalDate anneeUniversitaire;
    private boolean estValide;

    @ManyToMany(mappedBy = "reservations", cascade = CascadeType.ALL)
    private List<Etudiant> etudiants;


}
