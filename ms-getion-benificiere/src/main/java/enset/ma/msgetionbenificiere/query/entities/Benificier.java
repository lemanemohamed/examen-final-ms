package enset.ma.msgetionbenificiere.query.entities;

import enset.ma.msgetionbenificiere.command.enums.TypePersone;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Benificier {
    @Id
    private String id;
    private String name;
    private String prenom;
    private String RIB;
    @Enumerated(value = EnumType.STRING)
    private TypePersone statusPersone;
}
