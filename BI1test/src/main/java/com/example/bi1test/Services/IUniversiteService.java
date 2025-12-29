package com.example.bi1test.Services;

import com.example.bi1test.Domains.Universite;

import java.util.List;

public interface IUniversiteService {
    public List<Universite> retrieveallUniversites();
    public Universite addUniversite(Universite universite);
    public Universite updateUniversite(Universite universite);
    public Universite retrieveUniversite(Long idUniversite);
    public Universite affecterFoyerAUniversite(Long idFoyer, String nomUniversite);
    public Universite desaffecterFoyerAUniversite(long idUniversite);
}
