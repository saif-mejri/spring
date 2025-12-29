package com.example.bi1test.Controllers;

import com.example.bi1test.Domains.Etudiant;
import com.example.bi1test.Services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiant")
public class EtudiantController {


    @Autowired
    EtudiantService etudiantservice ;

    //POST (insert in the database)
    @PostMapping
    public List<Etudiant> createEtudiant(@RequestBody List<Etudiant> etudiants) {
        return etudiantservice.addEtudiant(etudiants);
    }

    //DELETE (delete the student)
    @DeleteMapping("/{idEtudiant}")
    public  void deleteEtudiant(@PathVariable int idEtudiant) {
         etudiantservice.removeEtudiant(idEtudiant);

    }

    //PUT  (update the student)
    @PutMapping("/{idEtudiant}")
    public Etudiant updateEtudiant(@PathVariable int idEtudiant, @RequestBody Etudiant etudiant) {
        etudiant.setIdEtudiant(idEtudiant); //ensure the entity has the correct ID
        return etudiantservice.updateEtudiant(etudiant);
    }

    //GET (view a single student based on the provided ID)
    @GetMapping("/{idEtudiant}")
    public Etudiant getEtudiant(@PathVariable int idEtudiant) {
        return etudiantservice.retrieveEtudiant(idEtudiant);
    }

    //GET (view all students)
    @GetMapping
    public  List<Etudiant> getAllEtudiant() {
        return  etudiantservice.retrieveallEtudiants();
    }

}
