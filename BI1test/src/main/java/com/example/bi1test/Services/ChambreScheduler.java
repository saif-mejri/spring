package com.example.bi1test.Services;

import com.example.bi1test.Domains.Chambre;
import com.example.bi1test.Services.IChambreService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Component
public class ChambreScheduler {

    private final IChambreService chambreService;

    public ChambreScheduler(IChambreService chambreService) {
        this.chambreService = chambreService;
    }

    // Tous les jours à minuit
    @Scheduled(cron = "0 0 0 * * *")
    public void afficherChambresLibres() {

        log.info("===== CHAMBRES NON RÉSERVÉES POUR {} =====",
                LocalDate.now().getYear());

        List<Chambre> chambresLibres =
                chambreService.getChambresNonReserveesCetteAnnee();

        chambresLibres.forEach(c ->
                log.info("Chambre {} | Bloc {} | Type {}",
                        c.getNumeroChambre(),
                        c.getBloc().getNomBloc(),
                        c.getTypeC())
        );

        log.info("TOTAL : {} chambres libres", chambresLibres.size());
    }
}

