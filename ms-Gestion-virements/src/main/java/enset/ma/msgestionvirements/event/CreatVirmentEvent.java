package enset.ma.msgestionvirements.event;

import enset.ma.msgestionvirements.command.enums.EtatVirement;
import enset.ma.msgestionvirements.command.enums.TypeViremen;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreatVirmentEvent(String id, String beneficiaireId,
                                String ribCompteDebite,
                                BigDecimal montant,
                                String description,
                                LocalDateTime date,
                                TypeViremen type, EtatVirement etat) {
}
