package enset.ma.msgestionvirements.query.queryHandlers;

import enset.ma.msgestionvirements.query.Doa.VirementRepo;
import enset.ma.msgestionvirements.query.Queries.GetAllVirementQuery;
import enset.ma.msgestionvirements.query.dtos.ViremntResponceDto;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VirementQueryHandler {

    private final VirementRepo virementRepo;


    @QueryHandler
    public ViremntResponceDto getAllCustomer(GetAllVirementQuery getAllVirementQuery) {
        return new ViremntResponceDto(virementRepo.findAll());
    }
}
