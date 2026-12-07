package enset.ma.msgestionvirements.query.Controllers;

import enset.ma.msgestionvirements.query.Queries.GetAllVirementQuery;
import enset.ma.msgestionvirements.query.dtos.ViremntResponceDto;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/virement")
public class VirementqueryController {
    private final QueryGateway queryGateway;

    @GetMapping("")
    public CompletableFuture<ViremntResponceDto> getall(){
        CompletableFuture<ViremntResponceDto> query = queryGateway.query(new GetAllVirementQuery(), ViremntResponceDto.class);
        return  query;
    }
}
