package com.example.bi1test.Domains;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Foyer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idFoyer;
    private String nomFoyer;
    private long capaciteFoyer;

    @OneToOne
    @JsonBackReference
    private Universite universite;

    @OneToMany(mappedBy = "foyer")
    @JsonManagedReference
    private List<Bloc> blocs;

    public Bloc[] getBloc() {
        return new Bloc[0];
    }
}
