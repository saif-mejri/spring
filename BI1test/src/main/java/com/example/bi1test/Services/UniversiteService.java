package com.example.bi1test.Services;

import com.example.bi1test.Domains.Foyer;
import com.example.bi1test.Repositories.FoyerRepository;
import com.example.bi1test.Repositories.UniversiteRepository;
import com.example.bi1test.Domains.Universite;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversiteService implements IUniversiteService {

    @Autowired
    UniversiteRepository universiteRepository;

    @Autowired
    FoyerRepository  foyerRepository;

    @Override
    public List<Universite> retrieveallUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite addUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite updateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public Universite retrieveUniversite(Long idUniversite) {
        return universiteRepository.findById(idUniversite).orElseThrow() ;
    }

    @Override
    public Universite affecterFoyerAUniversite(Long idFoyer, String nomUniversite) {
        // Récupérer le Foyer par son ID
        Foyer foyer = foyerRepository.findById(idFoyer).orElse(null);

        // get uni name
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);

        // Affecter le Foyer à l'Université
        if (universite != null && foyer != null) {
            universite.setFoyer(foyer);
            universiteRepository.save(universite);
        }
        return universite;
    }

    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {

        Universite universite = universiteRepository.findById(idUniversite).orElse(null);

        if (universite != null && universite.getFoyer() != null) {
            universite.setFoyer(null);
            universiteRepository.save(universite);
        }

        return universite;
    }

}
