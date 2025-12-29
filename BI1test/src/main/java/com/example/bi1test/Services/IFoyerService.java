package com.example.bi1test.Services;

import com.example.bi1test.Domains.Foyer;

import java.util.List;

public interface IFoyerService {
        public List<Foyer> retrieveAllFoyers();
        public Foyer addFoyer(Foyer f);
        public Foyer updateFoyer(Foyer f);
        public Foyer retrieveFoyer(long idFoyer);
        public void removeFoyer(long idFoyer);
        public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) ;


}
