package enset.ma.msgetionbenificiere.command.commands;

import enset.ma.msgetionbenificiere.command.enums.TypePersone;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CommandCreatBenificier(@TargetAggregateIdentifier String id,String name, String prenom, String RIB, TypePersone statusPersone) {
}
