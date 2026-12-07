package enset.ma.msgetionbenificiere.command.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteBenificierCommand(@TargetAggregateIdentifier String id) {
}
