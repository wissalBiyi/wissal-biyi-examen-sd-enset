
package net.biyi.beneficiaryservice.commands.aggregates;

import net.biyi.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.biyi.beneficiaryservice.events.BeneficiaryCreatedEvent;
import net.biyi.beneficiaryservice.enums.TypePersonne;

import org.axonframework.extension.spring.stereotype.EventSourced;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;
import org.axonframework.eventsourcing.annotation.EventSourcingHandler;
import org.axonframework.eventsourcing.annotation.reflection.EntityCreator;

@EventSourced(tagKey = "id")
public class BeneficiaryAggregate {

    private String id;
    private String nom;
    private String prenom;
    private String rib;
    private TypePersonne typePersonne;

    // Commande de création
    @CommandHandler
    public static BeneficiaryAggregate handle(
            CreateBeneficiaryCommand command,
            EventAppender eventAppender) {

        if (command.nom() == null || command.nom().isBlank()) {
            throw new IllegalArgumentException("Le nom est obligatoire");
        }

        if (command.prenom() == null || command.prenom().isBlank()) {
            throw new IllegalArgumentException("Le prénom est obligatoire");
        }

        if (command.typePersonne() == null) {
            throw new IllegalArgumentException("Le type de personne est obligatoire");
        }

        if (!validateRib(command.rib())) {
            throw new IllegalArgumentException("RIB invalide");
        }

        eventAppender.append(
                new BeneficiaryCreatedEvent(
                        command.id(),
                        command.nom(),
                        command.prenom(),
                        command.rib(),
                        command.typePersonne()
                )
        );

        return new BeneficiaryAggregate();
    }

    // Validation du RIB : 24 chiffres
    private static boolean validateRib(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }

    // Reconstitution de l'état depuis les événements
    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.id();
        this.nom = event.nom();
        this.prenom = event.prenom();
        this.rib = event.rib();
        this.typePersonne = event.typePersonne();
    }

    // Constructeur utilisé par Axon
    @EntityCreator
    protected BeneficiaryAggregate() {
    }
}
