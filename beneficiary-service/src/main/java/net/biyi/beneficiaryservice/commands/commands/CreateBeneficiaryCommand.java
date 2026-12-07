
package net.biyi.beneficiaryservice.commands.commands;

import net.biyi.beneficiaryservice.enums.TypePersonne;

public record CreateBeneficiaryCommand(
        String id,
        String nom,
        String prenom,
        String rib,
        TypePersonne typePersonne
) {
}
