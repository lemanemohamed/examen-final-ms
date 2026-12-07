package enset.ma.msgestionvirements.query.entities;

import enset.ma.msgestionvirements.command.enums.EtatVirement;
import enset.ma.msgestionvirements.command.enums.TypeViremen;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Virement {
    @Id
    private String id;

    private String beneficiaireId;

    private String ribCompteDebite;

    private BigDecimal montant;

    private String description;

    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private TypeViremen type;

    @Enumerated(EnumType.STRING)
    private EtatVirement etat;
}
