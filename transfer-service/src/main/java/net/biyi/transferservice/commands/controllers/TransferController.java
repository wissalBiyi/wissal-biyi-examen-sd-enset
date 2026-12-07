
package net.biyi.transferservice.commands.controllers;

import net.biyi.transferservice.commands.commands.CreateTransferCommand;
import net.biyi.transferservice.commands.commands.UpdateTransferStatusCommand;
import net.biyi.transferservice.enums.TransferStatus;
import net.biyi.transferservice.queries.entities.Transfer;
import net.biyi.transferservice.queries.queries.GetAllTransfersQuery;
import net.biyi.transferservice.queries.queries.GetTransferByIdQuery;

import org.axonframework.messaging.commandhandling.gateway.CommandGateway;import org.axonframework.messaging.queryhandling.gateway.QueryGateway;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public TransferController(CommandGateway commandGateway,
                              QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    // Créer un virement
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createTransfer(
            @RequestParam("compteSource") String compteSource,
            @RequestParam("compteDestination") String compteDestination,
            @RequestParam("montant") BigDecimal montant) {

        String id = UUID.randomUUID().toString();

        CreateTransferCommand command = new CreateTransferCommand(
                id,
                compteSource,
                compteDestination,
                montant
        );

        commandGateway.sendAndWait(command);

        return id;
    }

    // Modifier le statut d'un virement
    @PutMapping("/{id}/status")
    public String updateStatus(
            @PathVariable("id") String id,
            @RequestParam("nouveauStatut") TransferStatus nouveauStatut) {

        UpdateTransferStatusCommand command =
                new UpdateTransferStatusCommand(id, nouveauStatut);

        commandGateway.sendAndWait(command);

        return "Statut du virement mis à jour";
    }

    // Récupérer tous les virements
    @GetMapping
    public List<Transfer> getAllTransfers() {
        return queryGateway.queryMany(
                new GetAllTransfersQuery(),
                Transfer.class
        ).join();
    }

    // Récupérer un virement par ID
    @GetMapping("/{id}")
    public Transfer getTransferById(@PathVariable("id") String id) {
        return queryGateway.query(
                new GetTransferByIdQuery(id),
                Transfer.class
        ).join();
    }
}
