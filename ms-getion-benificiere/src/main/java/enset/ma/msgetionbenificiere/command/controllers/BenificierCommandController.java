package enset.ma.msgetionbenificiere.command.controllers;

import enset.ma.msgetionbenificiere.command.commands.CommandCreatBenificier;
import enset.ma.msgetionbenificiere.command.dtos.Benificier;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/benificier/command")
@RequiredArgsConstructor
public class BenificierCommandController {
    private final CommandGateway commandGateway;

    @PostMapping("/createcustomer")
    public CompletableFuture<String> createCustomer(@RequestBody Benificier creatBenificier ) {
        CompletableFuture<String> send = commandGateway.send(new CommandCreatBenificier(
                UUID.randomUUID().toString(),
                creatBenificier.name(),
                creatBenificier.prenom(),
                creatBenificier.RIB(),
                creatBenificier.statusPersone()
        ));
        return send;
    }
}
