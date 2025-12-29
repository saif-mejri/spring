package com.example.bi1test.Services;

import com.example.bi1test.Domains.Chambre;
import com.example.bi1test.Domains.TypeChambre;

import java.util.List;

public interface IChambreService {

    public Chambre addChambre(Chambre chambre);
    public Chambre updateChambre(Chambre chambre);
    public List<Chambre> retrieveallChambres();
    public Chambre retrieveChambre(long idChambre);

    List<Chambre> getChambresParNomUniversite(String nomUniversite);

    List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC);

    List<Chambre> getChambresNonReserveesCetteAnnee();

}

