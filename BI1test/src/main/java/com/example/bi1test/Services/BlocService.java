package com.example.bi1test.Services;

import com.example.bi1test.Domains.Bloc;
import com.example.bi1test.Domains.Chambre;
import com.example.bi1test.Repositories.BlocRepository;
import com.example.bi1test.Repositories.ChambreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlocService implements  IBlocService {

    @Autowired
    BlocRepository  brepo;

    @Autowired
    ChambreRepository chambreRepository;

    @Override
    public Bloc addBloc(Bloc bloc) {

        return brepo.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return brepo.save(bloc);
    }

    @Override
    public void removeBloc(Long idBloc) {
      brepo.deleteById(idBloc);
    }

    @Override
    public Bloc retrieveBloc(Long idBloc) {
        return brepo.findById(idBloc).orElseThrow() ;
    }

    @Override
    public List<Bloc> retrieveBlocs() {
        return brepo.findAll() ;
    }

    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) {
        Bloc bloc = brepo.findById(idBloc).orElseThrow() ;

        if(bloc == null){
            return null; // Ou throw exception si tu préfères
        }
        List<Chambre> chambres = chambreRepository.findAllById(numChambre);

        for(Chambre chambre : chambres){
            chambre.setBloc(bloc);
            chambreRepository.save(chambre);

        }

        return bloc;
    }
}
