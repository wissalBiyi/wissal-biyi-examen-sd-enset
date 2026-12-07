package net.biyi.transferservice.commands.commands;

import net.biyi.transferservice.enums.TransferStatus;
import org.axonframework.modelling.annotation.TargetEntityId;

public class UpdateTransferStatusCommand {

    @TargetEntityId
    private String id;

    private TransferStatus nouveauStatut;

    public UpdateTransferStatusCommand() {
    }

    public UpdateTransferStatusCommand(String id, TransferStatus nouveauStatut) {
        this.id = id;
        this.nouveauStatut = nouveauStatut;
    }

    public String getId() {
        return id;
    }

    public TransferStatus getNouveauStatut() {
        return nouveauStatut;
    }
}