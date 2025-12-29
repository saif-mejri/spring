package com.example.bi1test.Services;


import com.example.bi1test.Domains.Bloc;
import com.example.bi1test.Domains.Chambre;
import com.example.bi1test.Domains.TypeChambre;
import com.example.bi1test.Domains.Universite;
import com.example.bi1test.Repositories.ChambreRepository;
import com.example.bi1test.Repositories.UniversiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ChambreService implements IChambreService {
    @Autowired
    ChambreRepository chambreRepository;

    @Autowired
    UniversiteRepository universiteRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> retrieveallChambres() {
        return chambreRepository.findAll() ;
    }

    @Override
    public Chambre retrieveChambre(long idChambre) {return chambreRepository.findById(idChambre).orElseThrow() ; }

    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {
        List<Chambre> chambres = new ArrayList<>();
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);
        if (universite != null && universite.getFoyer() != null) {
            for (Bloc bloc : universite.getFoyer().getBloc()) {
                chambres.addAll(bloc.getChambres());
            }
        }
        return chambres;
    }
    @Override
    public List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC) {
        // Solution 1: Keywords
        return chambreRepository.findByBlocIdBlocAndTypeC(idBloc, typeC);

    }

    @Override
    public List<Chambre> getChambresNonReserveesCetteAnnee() {

        int annee = LocalDate.now().getYear();

        LocalDate anneeUniversitaire = LocalDate.of(annee, 1, 1);

        return chambreRepository.findChambresNonReserveesPourAnnee(
                anneeUniversitaire
        );
    }

}
