package enset.ma.msgetionbenificiere.query.controller;

import enset.ma.msgetionbenificiere.query.dtos.BenificierResponceDto;
import enset.ma.msgetionbenificiere.query.queries.GetAllBenificierQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/benificier")
public class BenificierQueryController {
    private final QueryGateway queryGateway;

    @GetMapping("")
    public CompletableFuture<BenificierResponceDto> getall() {
        CompletableFuture<BenificierResponceDto> query = queryGateway.query(new GetAllBenificierQuery(), BenificierResponceDto.class);
        return query;

    }
}
