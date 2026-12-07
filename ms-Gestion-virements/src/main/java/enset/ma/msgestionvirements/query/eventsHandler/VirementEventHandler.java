package enset.ma.msgestionvirements.query.eventsHandler;

import enset.ma.msgestionvirements.event.CreatVirmentEvent;
import enset.ma.msgestionvirements.query.Doa.VirementRepo;
import enset.ma.msgestionvirements.query.entities.Virement;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VirementEventHandler {
    private final VirementRepo virementRepo;

    @EventHandler
    public void createvirementevent(CreatVirmentEvent creatVirmentEvent){
        virementRepo.save(new Virement(
                creatVirmentEvent.id(),
                creatVirmentEvent.beneficiaireId(),
                creatVirmentEvent.ribCompteDebite(),
                creatVirmentEvent.montant(),
                creatVirmentEvent.description(),
                creatVirmentEvent.date(),
                creatVirmentEvent.type(),
                creatVirmentEvent.etat()
        ));
    }

}
