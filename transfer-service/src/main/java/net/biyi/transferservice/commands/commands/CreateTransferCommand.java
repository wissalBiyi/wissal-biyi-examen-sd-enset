
package net.biyi.transferservice.commands.commands;

import java.math.BigDecimal;

public class CreateTransferCommand {

    private String id;
    private String compteSource;
    private String compteDestination;
    private BigDecimal montant;

    public CreateTransferCommand() {
    }

    public CreateTransferCommand(String id,
                                 String compteSource,
                                 String compteDestination,
                                 BigDecimal montant) {
        this.id = id;
        this.compteSource = compteSource;
        this.compteDestination = compteDestination;
        this.montant = montant;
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
}
