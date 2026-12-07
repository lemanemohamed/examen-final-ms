package enset.ma.msgetionbenificiere.command.dtos;

import enset.ma.msgetionbenificiere.command.enums.TypePersone;

public record Benificier(String name, String prenom, String RIB, TypePersone statusPersone) {
}
