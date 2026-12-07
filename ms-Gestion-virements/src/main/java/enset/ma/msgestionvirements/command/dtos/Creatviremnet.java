package enset.ma.msgestionvirements.command.dtos;

import enset.ma.msgestionvirements.command.enums.EtatVirement;
import enset.ma.msgestionvirements.command.enums.TypeViremen;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Creatviremnet(String beneficiaireId,
                            String ribCompteDebite,
                            BigDecimal montant,
                            String description,
                            LocalDateTime date,
                            TypeViremen type,
                            EtatVirement etat) {
}
