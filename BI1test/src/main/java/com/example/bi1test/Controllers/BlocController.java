package com.example.bi1test.Controllers;

import com.example.bi1test.Domains.Bloc;
import com.example.bi1test.Services.BlocService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bloc")
public class BlocController {

    @Autowired
    BlocService blocService;

    //POST (insert in the database)
    @PostMapping
    public Bloc createBloc(@RequestBody Bloc  bloc) {
        return blocService.addBloc(bloc);
    }

    //DELETE (delete the bloc)
    @DeleteMapping("/{idBloc}")
    public  void deleteBloc(@PathVariable long idBloc) {
        blocService.removeBloc(idBloc);

    }

    //PUT  (update the bloc)
    @PutMapping("/{idBloc}")
    public Bloc updateBloc(@PathVariable long idBloc, @RequestBody Bloc bloc) {
        bloc.setIdBloc(idBloc); //ensure the entity has the correct ID
        return blocService.updateBloc(bloc);
    }

    //GET (view a single bloc based on the provided ID)
    @GetMapping("/{idBloc}")
    public Bloc getBloc(@PathVariable long idBloc) {
        return blocService.retrieveBloc(idBloc);
    }

    //GET (view all blocs)
    @GetMapping
    public  List<Bloc> getAllBlocs() {
        return  blocService.retrieveBlocs();
    }

    @PutMapping("/affecter-chambres/{idBloc}")
    public ResponseEntity<Bloc> affecterChambresABloc(
            @RequestBody List<Long> numChambre,
            @PathVariable long idBloc) {
        Bloc bloc = blocService.affecterChambresABloc(numChambre, idBloc);
        return ResponseEntity.ok(bloc);
    }

}
