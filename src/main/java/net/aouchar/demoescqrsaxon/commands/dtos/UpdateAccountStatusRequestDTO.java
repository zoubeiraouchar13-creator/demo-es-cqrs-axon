package net.aouchar.demoescqrsaxon.commands.dtos;

import net.aouchar.demoescqrsaxon.enums.AccountStatus;

public record UpdateAccountStatusRequestDTO(String accountId, double amount, AccountStatus status) {
}
