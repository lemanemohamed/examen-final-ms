package enset.ma.msgetionbenificiere.query.eventhandler;

import enset.ma.msgetionbenificiere.events.CreatBenificierEvent;
import enset.ma.msgetionbenificiere.query.dao.BenificiereRepo;
import enset.ma.msgetionbenificiere.query.entities.Benificier;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BenificierEventHandler {
    private final BenificiereRepo benificiereRepo;

    @EventHandler
    public void createbenificierevent(CreatBenificierEvent creatBenificierEvent){
        benificiereRepo.save(new Benificier(
                creatBenificierEvent.id(),
                creatBenificierEvent.name(),
                creatBenificierEvent.prenom(),
                creatBenificierEvent.RIB(),
                creatBenificierEvent.statusPersone()
        ));
    }
}
