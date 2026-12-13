package net.aouchar.demoescqrsaxon.commands.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.aouchar.demoescqrsaxon.commands.commands.AddAccountCommand;
import net.aouchar.demoescqrsaxon.commands.commands.CreditAccountCommand;
import net.aouchar.demoescqrsaxon.commands.commands.DebitAccountCommand;
import net.aouchar.demoescqrsaxon.commands.commands.UpdateAccountStatusCommand;
import net.aouchar.demoescqrsaxon.enums.AccountStatus;
import net.aouchar.demoescqrsaxon.events.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private AccountStatus status;

    //Pour Axon
    public AccountAggregate(){ }

    @CommandHandler
    public AccountAggregate(AddAccountCommand command){
        log.info("############# AddAccountCommand received #############");
        if(command.getInitialBalance()<=0) throw new IllegalArgumentException("Balance must be positive");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getId(),
                command.getInitialBalance(),
                AccountStatus.CREATED,
                command.getCurrency()
                ));

        AggregateLifecycle.apply(new AccountActivatedEvent(
                command.getId(),
                AccountStatus.ACTIVATED
        ));
    }

    @CommandHandler
    public void handle(CreditAccountCommand command){
        log.info("############# CreditAccountCommand received #############");
        if(status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("The account "+ command.getId()+"is not activated");
        if (command.getAmount() <= 0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler
    public void handle(DebitAccountCommand command){
        log.info("############# DebitAccountCommand received #############");
        if(!status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("The account " + command.getId() + " is not activated");
        if(balance < command.getAmount()) throw new RuntimeException("The balance is not sufficient exception");

        if (command.getAmount() <= 0) throw new IllegalArgumentException("Amount must be positive");
        AggregateLifecycle.apply(new AccountDebitedEvent(
                command.getId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler
    public void handle(UpdateAccountStatusCommand command){
        log.info("############# UpdateAccountStatusCommand received #############");
        if(command.getStatus() == status) throw new RuntimeException("This account is already " + command.getStatus());

        AggregateLifecycle.apply(new AccountStatusUpdatedEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("############# AddAccountEvent occurred #############");
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("############# AccountCreditedEvent occurred #############");
        this.accountId = event.getAccountId();
        this.balance = this.balance + event.getAmount();
    }

    @EventSourcingHandler
    public void on(AccountActivatedEvent event){
        log.info("############# AccountActivatedEvent occurred #############");
        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("############# AccountDebitedEvent occurred #############");
        this.accountId = event.getAccountId();
        this.balance = this.balance - event.getAmount();
    }

    @EventSourcingHandler
    public void on(AccountStatusUpdatedEvent event){
        log.info("############# AccountStatusUpdatedEvent occurred #############");
        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }
}
