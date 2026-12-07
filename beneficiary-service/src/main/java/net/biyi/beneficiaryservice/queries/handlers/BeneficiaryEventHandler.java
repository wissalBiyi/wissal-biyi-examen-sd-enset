
package net.biyi.beneficiaryservice.queries.handlers;

import net.biyi.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.biyi.beneficiaryservice.queries.entities.Beneficiary;
import net.biyi.beneficiaryservice.queries.repositories.BeneficiaryRepository;

import org.axonframework.messaging.eventhandling.annotation.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryEventHandler(
            BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    // Écouter l'événement de création d'un bénéficiaire
    @EventHandler
    @Transactional
    public void on(BeneficiaryCreatedEvent event) {

        Beneficiary beneficiary = new Beneficiary(
                event.id(),
                event.nom(),
                event.prenom(),
                event.rib(),
                event.typePersonne()
        );

        beneficiaryRepository.save(beneficiary);

        System.out.println(
                "Bénéficiaire enregistré : " + event.nom()
        );
    }
}
