
package net.biyi.beneficiaryservice.events;

import net.biyi.beneficiaryservice.enums.TypePersonne;
import org.axonframework.eventsourcing.annotation.EventTag;

public record BeneficiaryCreatedEvent(
        @EventTag String id,
        String nom,
        String prenom,
        String rib,
        TypePersonne typePersonne
) {
}
