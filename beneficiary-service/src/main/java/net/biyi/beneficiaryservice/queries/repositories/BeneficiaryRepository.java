
package net.biyi.beneficiaryservice.queries.repositories;

import net.biyi.beneficiaryservice.queries.entities.Beneficiary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BeneficiaryRepository
        extends JpaRepository<Beneficiary, String> {

    Optional<Beneficiary> findByRib(String rib);

    boolean existsByRib(String rib);
}
