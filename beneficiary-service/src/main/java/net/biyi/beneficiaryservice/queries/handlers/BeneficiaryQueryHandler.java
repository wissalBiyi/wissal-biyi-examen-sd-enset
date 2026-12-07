
package net.biyi.beneficiaryservice.queries.handlers;

import net.biyi.beneficiaryservice.queries.entities.Beneficiary;
import net.biyi.beneficiaryservice.queries.queries.GetAllBeneficiariesQuery;
import net.biyi.beneficiaryservice.queries.queries.GetBeneficiaryByIdQuery;
import net.biyi.beneficiaryservice.queries.repositories.BeneficiaryRepository;

import org.axonframework.messaging.queryhandling.annotation.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryQueryHandler(
            BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    // Récupérer tous les bénéficiaires
    @QueryHandler
    public List<Beneficiary> handle(GetAllBeneficiariesQuery query) {
        return beneficiaryRepository.findAll();
    }

    // Récupérer un bénéficiaire par son identifiant
    @QueryHandler
    public Beneficiary handle(GetBeneficiaryByIdQuery query) {
        return beneficiaryRepository.findById(query.id())
                .orElseThrow(() ->
                        new RuntimeException("Bénéficiaire introuvable"));
    }
}
