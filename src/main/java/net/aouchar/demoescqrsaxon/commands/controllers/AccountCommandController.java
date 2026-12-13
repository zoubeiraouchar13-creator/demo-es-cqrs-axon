package net.aouchar.demoescqrsaxon.commands.controllers;

import net.aouchar.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.aouchar.demoescqrsaxon.commands.commands.CreditAccountCommand;
import net.aouchar.demoescqrsaxon.commands.commands.DebitAccountCommand;
import net.aouchar.demoescqrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.aouchar.demoescqrsaxon.commands.dtos.AddNewAccountRequestDTO;
import net.aouchar.demoescqrsaxon.commands.dtos.CreditAccountRequestDTO;
import net.aouchar.demoescqrsaxon.commands.dtos.DebitAccountRequestDTO;
import net.aouchar.demoescqrsaxon.commands.dtos.UpdateAccountStatusRequestDTO;
import org.apache.el.stream.Stream;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/accounts")
public class AccountCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public AccountCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddNewAccountRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
        return response;
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new CreditAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new DebitAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }

    @PutMapping("/updateStatus")
    public CompletableFuture<String> updateStatus(@RequestBody UpdateAccountStatusRequestDTO request){
        CompletableFuture<String> response =  commandGateway.send(new UpdateAccountStatusCommand(
                request.accountId(),
                request.status()
        ));
        return response;
    }

    @ExceptionHandler(Exception.class)
    public String exceptionhandler(Exception exception) {
        return exception.getMessage();
    }

    @GetMapping("/event/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return (Stream) eventStore.readEvents(accountId).asStream();
    }
        
}
