
package net.biyi.transferservice.queries.handlers;

import net.biyi.transferservice.events.TransferCreatedEvent;
import net.biyi.transferservice.events.TransferStatusUpdatedEvent;
import net.biyi.transferservice.queries.entities.Transfer;
import net.biyi.transferservice.queries.repositories.TransferRepository;

import org.axonframework.messaging.eventhandling.annotation.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransferEventHandler {

    private final TransferRepository transferRepository;

    public TransferEventHandler(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    // Enregistrer un nouveau virement dans la projection
    @EventHandler
    @Transactional
    public void on(TransferCreatedEvent event) {

        Transfer transfer = new Transfer(
                event.getId(),
                event.getCompteSource(),
                event.getCompteDestination(),
                event.getMontant(),
                event.getStatut()
        );

        transferRepository.save(transfer);
    }

    // Mettre à jour le statut du virement
    @EventHandler
    @Transactional
    public void on(TransferStatusUpdatedEvent event) {

        Transfer transfer = transferRepository.findById(event.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Virement introuvable"));

        transfer.setStatut(event.getNouveauStatut());

        transferRepository.save(transfer);
    }
}
