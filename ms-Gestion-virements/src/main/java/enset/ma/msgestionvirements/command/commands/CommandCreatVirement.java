package enset.ma.msgestionvirements.command.commands;

import enset.ma.msgestionvirements.command.enums.EtatVirement;
import enset.ma.msgestionvirements.command.enums.TypeViremen;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CommandCreatVirement(@TargetAggregateIdentifier String id, String beneficiaireId,
                                   String ribCompteDebite,
                                   BigDecimal montant,
                                   String description,
                                   LocalDateTime date,
                                   TypeViremen type,
                                   EtatVirement etat) {
}
