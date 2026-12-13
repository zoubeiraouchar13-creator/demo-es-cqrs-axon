package net.aouchar.demoescqrsaxon.query.dtos;

import net.aouchar.demoescqrsaxon.query.entities.Account;
import net.aouchar.demoescqrsaxon.query.entities.AccountOperation;

import java.util.List;

public record AccountStatementResponseDTO(
        Account account, List<AccountOperation> operations
) {

}
