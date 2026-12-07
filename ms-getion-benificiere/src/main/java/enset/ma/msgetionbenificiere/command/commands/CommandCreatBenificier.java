package enset.ma.msgetionbenificiere.command.commands;

import enset.ma.msgetionbenificiere.command.enums.TypePersone;

public record CommandCreatBenificier(String name, String prenom, String RIB, TypePersone statusPersone) {
}
