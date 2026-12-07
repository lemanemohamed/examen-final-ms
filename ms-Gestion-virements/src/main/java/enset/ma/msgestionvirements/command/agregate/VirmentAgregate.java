package enset.ma.msgestionvirements.command.agregate;

import enset.ma.msgestionvirements.command.commands.CommandCreatVirement;
import enset.ma.msgestionvirements.event.CreatVirmentEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor @NoArgsConstructor
public class VirmentAgregate {
    @AggregateIdentifier
    private String virmentid;
    @CommandHandler
    public VirmentAgregate(CommandCreatVirement commandCreatVirement) {
        AggregateLifecycle.apply(new CreatVirmentEvent(
                commandCreatVirement.id(),
                commandCreatVirement.beneficiaireId(),
                commandCreatVirement.ribCompteDebite(),
                commandCreatVirement.montant(),
                commandCreatVirement.description(),
                commandCreatVirement.date(),
                commandCreatVirement.type(),
                commandCreatVirement.etat()
        ));
    }
    @EventSourcingHandler
    public void handlCustomerCreateEvent(CreatVirmentEvent creatVirmentEvent){
        virmentid=creatVirmentEvent.id();

    }
}
