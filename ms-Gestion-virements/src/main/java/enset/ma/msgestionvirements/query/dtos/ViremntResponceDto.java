package enset.ma.msgestionvirements.query.dtos;

import enset.ma.msgestionvirements.query.entities.Virement;

import java.util.List;

public record ViremntResponceDto(List<Virement> virements) {
}
