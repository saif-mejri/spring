package com.example.bi1test.Controllers;

import com.example.bi1test.Domains.Foyer;
import com.example.bi1test.Services.FoyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foyer")
public class FoyerController {

    @Autowired
    FoyerService  foyerService;

    //POST (insert in the database)
    @PostMapping
    public Foyer createFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    //DELETE (delete the foyer)
    @DeleteMapping("/{idFoyer}")
    public void deleteFoyer(@PathVariable long idFoyer) {
        foyerService.removeFoyer(idFoyer);

    }

    //PUT  (update the foyer)
    @PutMapping("/{idFoyer}")
    public Foyer updateFoyer(@PathVariable long idFoyer, @RequestBody Foyer foyer) {
        foyer.setIdFoyer(idFoyer); //ensure the entity has the correct ID
        return foyerService.updateFoyer(foyer);
    }

    //GET (view a single foyer based on the provided ID)
    @GetMapping("/{idFoyer}")
    public Foyer getFoyer(@PathVariable long idFoyer) {
        return foyerService.retrieveFoyer(idFoyer);
    }

    //GET (view all foyers)
    @GetMapping
    public  List<Foyer> getAllFoyer() {
        return  foyerService.retrieveAllFoyers();
    }


    @PostMapping("/addFoyer/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite(
            @RequestBody Foyer foyer,
            @PathVariable long idUniversite) {

        return foyerService.ajouterFoyerEtAffecterAUniversite(foyer, idUniversite);
    }


}
