package com.example.bi1test.Services;

import com.example.bi1test.Domains.Bloc;

import java.util.List;

public interface IBlocService {

    public Bloc addBloc(Bloc bloc);
    public Bloc updateBloc(Bloc bloc);
    public void removeBloc(Long idBloc);
    public Bloc retrieveBloc(Long idBloc);
    public List<Bloc> retrieveBlocs();

    Bloc affecterChambresABloc(List<Long> numChambre, long idBloc);
}
