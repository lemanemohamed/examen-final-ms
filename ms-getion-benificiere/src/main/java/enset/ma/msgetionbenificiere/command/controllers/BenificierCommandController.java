package enset.ma.msgetionbenificiere.command.controllers;

import enset.ma.msgetionbenificiere.command.commands.CommandCreatBenificier;
import enset.ma.msgetionbenificiere.command.commands.CommandUpdateBenificier;
import enset.ma.msgetionbenificiere.command.commands.DeleteBenificierCommand;
import enset.ma.msgetionbenificiere.command.dtos.Benificier;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/benificier/command")
@RequiredArgsConstructor
public class BenificierCommandController {
    private final CommandGateway commandGateway;

    @PostMapping("/createbenificier")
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
    @PostMapping("/updatebenificier")
    public CompletableFuture<String> updateCustomer(@RequestBody Benificier creatBenificier,@RequestParam String id ) {
        CompletableFuture<String> send = commandGateway.send(new CommandUpdateBenificier(
                id,
                creatBenificier.name(),
                creatBenificier.prenom(),
                creatBenificier.RIB(),
                creatBenificier.statusPersone()
        ));
        return send;
    }
    @DeleteMapping("/deletebenificier/{id}")
    public CompletableFuture<String> deletecustomer(@RequestParam String benificierId){
        CompletableFuture<String> send = commandGateway.send(new DeleteBenificierCommand(
                benificierId
        ));
        return send;
    }
}
