
package net.biyi.transferservice.commands.aggregates;

import net.biyi.transferservice.commands.commands.CreateTransferCommand;
import net.biyi.transferservice.commands.commands.UpdateTransferStatusCommand;
import net.biyi.transferservice.enums.TransferStatus;
import net.biyi.transferservice.events.TransferCreatedEvent;
import net.biyi.transferservice.events.TransferStatusUpdatedEvent;

import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;

import java.math.BigDecimal;

@EventSourced(tagKey = "id")
public class TransferAggregate {

    private String id;
    private String compteSource;
    private String compteDestination;
    private BigDecimal montant;
    private TransferStatus statut;

    @EntityCreator
    public TransferAggregate() {
    }

    // Création d'un virement
    @CommandHandler
    public static TransferAggregate handle(
            CreateTransferCommand command,
            EventAppender eventAppender) {

        // Vérification du montant
        if (command.getMontant() == null ||
                command.getMontant().compareTo(BigDecimal.valueOf(100)) <= 0) {
            throw new IllegalArgumentException(
                    "Le montant du virement doit être strictement supérieur à 100 DH"
            );
        }

        // Vérification des comptes
        if (command.getCompteSource() == null ||
                command.getCompteDestination() == null ||
                command.getCompteSource().isBlank() ||
                command.getCompteDestination().isBlank()) {
            throw new IllegalArgumentException("Les comptes sont obligatoires");
        }

        // Vérification du solde
        if (!verifierSolde(command.getCompteSource(), command.getMontant())) {
            throw new IllegalArgumentException(
                    "Solde insuffisant dans le compte source"
            );
        }

        // Création de l'événement
        TransferCreatedEvent event = new TransferCreatedEvent(
                command.getId(),
                command.getCompteSource(),
                command.getCompteDestination(),
                command.getMontant(),
                TransferStatus.EN_ATTENTE
        );

        eventAppender.append(event);

        return new TransferAggregate();
    }

    // Simulation de la vérification du solde
    private static boolean verifierSolde(
            String compteSource,
            BigDecimal montant) {

        BigDecimal soldeDisponible = BigDecimal.valueOf(10000);

        return soldeDisponible.compareTo(montant) >= 0;
    }

    // Mise à jour du statut
    @CommandHandler
    public void handle(
            UpdateTransferStatusCommand command,
            EventAppender eventAppender) {

        if (this.id == null) {
            throw new IllegalArgumentException("Virement introuvable");
        }

        if (!transitionAutorisee(this.statut, command.getNouveauStatut())) {
            throw new IllegalArgumentException(
                    "Transition de statut non autorisée : "
                            + this.statut + " vers " + command.getNouveauStatut()
            );
        }

        eventAppender.append(
                new TransferStatusUpdatedEvent(
                        this.id,
                        this.statut,
                        command.getNouveauStatut()
                )
        );
    }

    // Vérification des transitions autorisées
    private boolean transitionAutorisee(
            TransferStatus ancien,
            TransferStatus nouveau) {

        if (ancien == null || nouveau == null) {
            return false;
        }

        return ancien == TransferStatus.EN_ATTENTE &&
                (nouveau == TransferStatus.EXECUTE ||
                        nouveau == TransferStatus.REJETE ||
                        nouveau == TransferStatus.ANNULE);
    }

    // Application de l'événement de création
    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.getId();
        this.compteSource = event.getCompteSource();
        this.compteDestination = event.getCompteDestination();
        this.montant = event.getMontant();
        this.statut = event.getStatut();
    }

    // Application de l'événement de changement de statut
    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        this.statut = event.getNouveauStatut();
    }
}
