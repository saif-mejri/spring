package com.example.bi1test.Services;

import com.example.bi1test.Repositories.ReservrationRepository;
import com.example.bi1test.Domains.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService implements IReservationService {

    @Autowired
    ReservrationRepository  reservationRepository;


    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        return reservationRepository.findById(idReservation).orElseThrow() ;
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            LocalDate anneeUniversite,
            String nomUniversite) {

        return reservationRepository.getReservationsParAnneeEtUniversite(anneeUniversite, nomUniversite);
    }
}
