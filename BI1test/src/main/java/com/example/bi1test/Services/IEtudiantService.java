package com.example.bi1test.Services;

import com.example.bi1test.Domains.Etudiant;

import java.util.List;

public interface IEtudiantService {

   public List<Etudiant> retrieveallEtudiants();
   public List<Etudiant> addEtudiant(List<Etudiant> etudiants);
   public Etudiant updateEtudiant(Etudiant etudiant);
   public Etudiant retrieveEtudiant(int idEtudiant);
   public void removeEtudiant(int idEtudiant);
}
