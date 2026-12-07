package net.biyi.transferservice.events;

import net.biyi.transferservice.enums.TransferStatus;
import org.axonframework.eventsourcing.annotation.EventTag;

import java.math.BigDecimal;

public class TransferCreatedEvent {

    @EventTag
    private String id;

    private String compteSource;
    private String compteDestination;
    private BigDecimal montant;
    private TransferStatus statut;

    public TransferCreatedEvent() {
    }

    public TransferCreatedEvent(
            String id,
            String compteSource,
            String compteDestination,
            BigDecimal montant,
            TransferStatus statut) {
        this.id = id;
        this.compteSource = compteSource;
        this.compteDestination = compteDestination;
        this.montant = montant;
        this.statut = statut;
    }

    public String getId() {
        return id;
    }

    public String getCompteSource() {
        return compteSource;
    }

    public String getCompteDestination() {
        return compteDestination;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public TransferStatus getStatut() {
        return statut;
    }
}