package com.example.bi1test.Services;

import com.example.bi1test.Domains.Reservation;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface IReservationService {

    public List<Reservation>  retrieveAllReservations();
    public Reservation updateReservation(Reservation reservation);
    public Reservation retrieveReservation(String idReservation);
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            LocalDate anneeUniversite,
            String nomUniversite);
}
