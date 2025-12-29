package com.example.bi1test.Repositories;

import com.example.bi1test.Domains.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservrationRepository extends JpaRepository<Reservation, String>  {

    @Query("SELECT DISTINCT r FROM Reservation r " +
            "JOIN r.etudiants e " +
            "WHERE r.anneeUniversitaire = :anneeUniversite " +
            "AND EXISTS (SELECT 1 FROM Chambre c " +
            "            JOIN c.bloc b " +
            "            JOIN b.foyer f " +
            "            JOIN f.universite u " +
            "            WHERE r MEMBER OF c.reservation " +
            "            AND u.nomUniversite = :nomUniversite)")
    List<Reservation> getReservationsParAnneeEtUniversite(
            @Param("annee") LocalDate anneeUniversitaire,
            @Param("nom") String nomUniversite
    );


}
