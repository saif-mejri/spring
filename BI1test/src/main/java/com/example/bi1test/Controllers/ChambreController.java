package com.example.bi1test.Controllers;

import com.example.bi1test.Domains.Chambre;
import com.example.bi1test.Domains.TypeChambre;
import com.example.bi1test.Services.ChambreService;
import com.example.bi1test.Services.IChambreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chambre")
public class ChambreController {

    @Autowired
    ChambreService chambreService;



    //POST (insert in the database)
    @PostMapping("/addchambre")
    public Chambre createChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    //PUT  (update the room)
    @PutMapping("/updatechambre/{idChambre}")
    public Chambre updateChambre(@PathVariable long idChambre, @RequestBody Chambre chambre) {
        chambre.setId(idChambre); //ensure the entity has the correct ID
        return chambreService.updateChambre(chambre);
    }

    //GET (view a single room based on the provided ID)
    @GetMapping("/id/{idChambre}")
    public Chambre getBloc(@PathVariable long  idChambre) {
        return chambreService.retrieveChambre(idChambre);
    }

    //GET (view all rooms)
    @GetMapping
    public  List<Chambre> getAllChambres() {
        return  chambreService.retrieveallChambres();
    }


    //GET (chambres par nom université)
    @GetMapping("/universite/{nomUniversite}")
    public List<Chambre> getChambresParNomUniversite(@PathVariable String nomUniversite) {
        return chambreService.getChambresParNomUniversite(nomUniversite);
    }
    //GET (chambres par bloc et type)
    @GetMapping("/bloc/{idBloc}/type/{typeC}")
    public List<Chambre> getChambresParBlocEtType(@PathVariable long idBloc, @PathVariable TypeChambre typeC) {
        return chambreService.getChambresParBlocEtType(idBloc, typeC);
    }

    @GetMapping("/libres-annee")
    public List<Chambre> chambresNonReservees() {
        return chambreService.getChambresNonReserveesCetteAnnee();
    }


}
