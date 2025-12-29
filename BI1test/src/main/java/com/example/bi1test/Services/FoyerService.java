package com.example.bi1test.Services;

import com.example.bi1test.Domains.Foyer;
import com.example.bi1test.Domains.Universite;
import com.example.bi1test.Repositories.FoyerRepository;
import com.example.bi1test.Repositories.UniversiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoyerService implements IFoyerService {

    @Autowired
    FoyerRepository foyerRepository;

    @Autowired
    UniversiteRepository universiteRepository;


    @Override
    public List<Foyer> retrieveAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public Foyer updateFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public Foyer retrieveFoyer(long idFoyer) {
        return foyerRepository.findById(idFoyer).orElseThrow() ;
    }

    @Override
    public void removeFoyer(long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }


    @Override
    public Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, long idUniversite) {

        Universite universite = universiteRepository.findById(idUniversite)
                .orElseThrow(() -> new RuntimeException("Université introuvable"));
        ;
        // Enregistrer foyer + blocs
        Foyer foyerSaved = foyerRepository.save(foyer);
        // Affecter le foyer à l'université
        universite.setFoyer(foyerSaved);
        universiteRepository.save(universite);

        return foyerSaved;
    }

}
