
package net.biyi.beneficiaryservice.commands.controllers;

import net.biyi.beneficiaryservice.commands.commands.CreateBeneficiaryCommand;
import net.biyi.beneficiaryservice.enums.TypePersonne;
import net.biyi.beneficiaryservice.queries.entities.Beneficiary;
import net.biyi.beneficiaryservice.queries.queries.GetAllBeneficiariesQuery;

import org.axonframework.messaging.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.queryhandling.gateway.QueryGateway;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import net.biyi.beneficiaryservice.queries.queries.GetBeneficiaryByIdQuery;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public BeneficiaryController(
            CommandGateway commandGateway,
            QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    // Créer un bénéficiaire
    @PostMapping
    public ResponseEntity<String> createBeneficiary(
            @RequestBody BeneficiaryRequest request) {

        String id = UUID.randomUUID().toString();

        CreateBeneficiaryCommand command = new CreateBeneficiaryCommand(
                id,
                request.nom(),
                request.prenom(),
                request.rib(),
                request.typePersonne()
        );

        commandGateway.sendAndWait(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Bénéficiaire créé avec l'identifiant : " + id);
    }
    // Consulter un bénéficiaire par son identifiant
    @GetMapping("/{id}")
    public Beneficiary getBeneficiaryById(
            @PathVariable String id) {

        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                Beneficiary.class
        ).join();
    }
    // Consulter tous les bénéficiaires
    @GetMapping
    @SuppressWarnings("unchecked")
    public List<Beneficiary> getAllBeneficiaries() {

        return (List<Beneficiary>) queryGateway.query(
                new GetAllBeneficiariesQuery(),
                List.class
        ).join();
    }

    // Données reçues dans la requête JSON
    public record BeneficiaryRequest(
            String nom,
            String prenom,
            String rib,
            TypePersonne typePersonne
    ) {
    }
}
