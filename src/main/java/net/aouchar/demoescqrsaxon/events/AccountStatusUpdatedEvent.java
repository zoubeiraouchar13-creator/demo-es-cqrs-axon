package net.aouchar.demoescqrsaxon.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.aouchar.demoescqrsaxon.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountStatusUpdatedEvent {
    private String accountId;
    private AccountStatus status;
}
