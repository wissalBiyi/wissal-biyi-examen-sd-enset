
package net.biyi.transferservice.events;

import net.biyi.transferservice.enums.TransferStatus;

public class TransferStatusUpdatedEvent {

    private String id;
    private TransferStatus ancienStatut;
    private TransferStatus nouveauStatut;

    public TransferStatusUpdatedEvent() {
    }

    public TransferStatusUpdatedEvent(String id,
                                      TransferStatus ancienStatut,
                                      TransferStatus nouveauStatut) {
        this.id = id;
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
    }

    public String getId() {
        return id;
    }

    public TransferStatus getAncienStatut() {
        return ancienStatut;
    }

    public TransferStatus getNouveauStatut() {
        return nouveauStatut;
    }
}
