package com.example.bi1test.Repositories;

import com.example.bi1test.Domains.Chambre;
import com.example.bi1test.Domains.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {

        Chambre findByNumeroChambre(long numeroChambre);
        List<Chambre> findByNumeroChambreIn(List<Long> numeroChambres);

        // Solution 1: Keywords
        List<Chambre> findByBlocIdBlocAndTypeC(long idBloc, TypeChambre typeC);

    @Query("""
    SELECT c FROM Chambre c
    WHERE NOT EXISTS (
        SELECT r FROM c.reservation r
        WHERE r.anneeUniversitaire = :currentYear
          AND r.estValide = true)
    """)
    List<Chambre> findChambresNonReserveesPourAnnee(
            @Param("currentYear") LocalDate currentYear
    );



}
