package enset.ma.msgestionvirements.command.controllers;

import enset.ma.msgestionvirements.command.commands.CommandCreatVirement;
import enset.ma.msgestionvirements.command.dtos.Creatviremnet;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/virement/command")
@RequiredArgsConstructor
public class VirementCommandController {
    private final CommandGateway commandGateway;
    @PostMapping("/createvirement")
    public CompletableFuture<String> createCustomer(@RequestBody Creatviremnet creatCustomer){
        CompletableFuture<String> send = commandGateway.send(new CommandCreatVirement(
                UUID.randomUUID().toString(),
                creatCustomer.beneficiaireId(),
                creatCustomer.ribCompteDebite(),
                creatCustomer.montant(),
                creatCustomer.description(),
                creatCustomer.date(),
                creatCustomer.type(),
                creatCustomer.etat()
        ));
        return send;

    }

}
