package enset.ma.msgetionbenificiere.command.aggregate;

import enset.ma.msgetionbenificiere.command.commands.CommandCreatBenificier;
import enset.ma.msgetionbenificiere.command.commands.CommandUpdateBenificier;
import enset.ma.msgetionbenificiere.command.commands.DeleteBenificierCommand;
import enset.ma.msgetionbenificiere.events.CreatBenificierEvent;
import enset.ma.msgetionbenificiere.events.DeleteBenificierEvent;
import enset.ma.msgetionbenificiere.events.UpdateBenificierEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor @NoArgsConstructor
public class BenificierAggregate {
    @AggregateIdentifier
    private String benificierid;

    @CommandHandler
    public BenificierAggregate(CommandCreatBenificier commandCreatBenificier ) {
        AggregateLifecycle.apply(new CreatBenificierEvent(
                commandCreatBenificier.id(),
                commandCreatBenificier.name(),
                commandCreatBenificier.prenom(),
                commandCreatBenificier.RIB(),
                commandCreatBenificier.statusPersone()
        ));
    }
    @EventSourcingHandler
    public void handlCustomerCreateEvent(CreatBenificierEvent creatBenificierEvent){
        benificierid=creatBenificierEvent.id();

    }
    @CommandHandler
    public void updatebenificierEvent(CommandUpdateBenificier commandUpdateBenificier ){
        AggregateLifecycle.apply(new UpdateBenificierEvent(
                commandUpdateBenificier.id(),
                commandUpdateBenificier.name(),
                commandUpdateBenificier.prenom(),
                commandUpdateBenificier.RIB(),
                commandUpdateBenificier.statusPersone()
        ));
    }
    @EventSourcingHandler
    public void handlUpdateCustomerEvent(CommandUpdateBenificier commandUpdateBenificier){
        benificierid=commandUpdateBenificier.id();
    }
    @CommandHandler
    public void deletebenificier(DeleteBenificierCommand deleteBenificierCommand){
        AggregateLifecycle.apply(new DeleteBenificierEvent(
                deleteBenificierCommand.id()
        ));
    }
    @EventSourcingHandler
    public void handldletebenificierEvent(DeleteBenificierEvent deleteBenificierEvent){
        System.out.println("deleted benificier");
    }
}
