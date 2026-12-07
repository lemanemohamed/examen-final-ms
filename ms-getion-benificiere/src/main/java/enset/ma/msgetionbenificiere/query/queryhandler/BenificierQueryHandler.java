package enset.ma.msgetionbenificiere.query.queryhandler;

import enset.ma.msgetionbenificiere.query.dao.BenificiereRepo;
import enset.ma.msgetionbenificiere.query.dtos.BenificierResponceDto;
import enset.ma.msgetionbenificiere.query.queries.GetAllBenificierQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BenificierQueryHandler {
    private final BenificiereRepo benificiereRepo;


    @QueryHandler
    public BenificierResponceDto getAllCustomer(GetAllBenificierQuery getAllBenificierQuery) {
        return new BenificierResponceDto(benificiereRepo.findAll());
    }
}
