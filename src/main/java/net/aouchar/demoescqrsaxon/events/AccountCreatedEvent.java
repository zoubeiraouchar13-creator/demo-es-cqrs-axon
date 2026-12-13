package net.aouchar.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.aouchar.demoescqrsaxon.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double initialBalance;
    private AccountStatus status;
    private String currency;
}
