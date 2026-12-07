
package net.biyi.transferservice.queries.entities;

import net.biyi.transferservice.enums.TransferStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;

import java.math.BigDecimal;

@Entity
@Table(name = "transfers")
public class Transfer {

    @Id
    private String id;

    @Column(nullable = false)
    private String compteSource;

    @Column(nullable = false)
    private String compteDestination;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal montant;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferStatus statut;

    public Transfer() {
    }

    public Transfer(String id, String compteSource,
                    String compteDestination, BigDecimal montant,
                    TransferStatus statut) {
        this.id = id;
        this.compteSource = compteSource;
        this.compteDestination = compteDestination;
        this.montant = montant;
        this.statut = statut;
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

    public TransferStatus getStatut() {
        return statut;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCompteSource(String compteSource) {
        this.compteSource = compteSource;
    }

    public void setCompteDestination(String compteDestination) {
        this.compteDestination = compteDestination;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public void setStatut(TransferStatus statut) {
        this.statut = statut;
    }
}
