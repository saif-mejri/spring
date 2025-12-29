package com.example.bi1test.Controllers;

import com.example.bi1test.Domains.Universite;
import com.example.bi1test.Services.UniversiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/universite")
public class UniversiteController {

    @Autowired
    UniversiteService  universiteService;

    //POST (insert in the database)
    @PostMapping
    public Universite createUniversite(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    //PUT  (update the university)
    @PutMapping("/{idUniversite}")
    public Universite updateUniversite(@PathVariable long idUniversite, @RequestBody Universite universite) {
        universite.setIdUniversite(idUniversite); //ensure the entity has the correct ID
        return universiteService.updateUniversite(universite);
    }

    //GET (view a single university based on the provided ID)
    @GetMapping("/{idUniversite}")
    public Universite getUniversite(@PathVariable long idUniversite) {
        return universiteService.retrieveUniversite(idUniversite);
    }

    @PutMapping("/affecter-foyer/{idFoyer}/{nomUniversite}")
    public ResponseEntity<Universite> affecterFoyerAUniversite(
            @PathVariable long idFoyer,
            @PathVariable String nomUniversite) {
        Universite universite = universiteService.affecterFoyerAUniversite(idFoyer, nomUniversite);
        return ResponseEntity.ok(universite);
    }
    @PutMapping("/desaffecter-foyer/{idUniversite}")
    public ResponseEntity<Universite> desaffecterFoyerAUniversite(@PathVariable long idUniversite) {
        Universite universite = universiteService.desaffecterFoyerAUniversite(idUniversite);
        return ResponseEntity.ok(universite);
    }
}
