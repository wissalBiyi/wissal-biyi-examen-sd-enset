
package net.biyi.transferservice.queries.handlers;

import net.biyi.transferservice.queries.entities.Transfer;
import net.biyi.transferservice.queries.queries.GetAllTransfersQuery;
import net.biyi.transferservice.queries.queries.GetTransferByIdQuery;
import net.biyi.transferservice.queries.repositories.TransferRepository;

import org.axonframework.messaging.queryhandling.annotation.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferQueryHandler {

    private final TransferRepository transferRepository;

    public TransferQueryHandler(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }

    // Récupérer tous les virements
    @QueryHandler
    public List<Transfer> handle(GetAllTransfersQuery query) {
        return transferRepository.findAll();
    }

    // Récupérer un virement par son ID
    @QueryHandler
    public Transfer handle(GetTransferByIdQuery query) {
        return transferRepository.findById(query.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Virement introuvable"));
    }
}
