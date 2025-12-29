package com.example.bi1test.Services;

import com.example.bi1test.Domains.Etudiant;
import com.example.bi1test.Repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService implements IEtudiantService {

   @Autowired
   EtudiantRepository etudiantRepository;


    @Override
    public List<Etudiant> retrieveallEtudiants() {
        return  etudiantRepository.findAll();
    }

    @Override
    public List<Etudiant> addEtudiant(List<Etudiant> etudiants) {
        return etudiantRepository.saveAll(etudiants);
    }


    @Override
    public Etudiant updateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public Etudiant retrieveEtudiant(int idEtudiant) {
        return etudiantRepository.findById(idEtudiant).orElseThrow() ;
    }

    @Override
    public void removeEtudiant(int idEtudiant) {
        etudiantRepository.deleteById(idEtudiant);
    }
}
