package net.aouchar.demoescqrsaxon.query.handlers;

import net.aouchar.demoescqrsaxon.query.dtos.AccountStatementResponseDTO;
import net.aouchar.demoescqrsaxon.query.entities.Account;
import net.aouchar.demoescqrsaxon.query.entities.AccountOperation;
import net.aouchar.demoescqrsaxon.query.queries.GetAccountStatementQuery;
import net.aouchar.demoescqrsaxon.query.queries.GetAllAccountsQuery;
import net.aouchar.demoescqrsaxon.query.queries.WatchEventQuery;
import net.aouchar.demoescqrsaxon.query.repository.AccountRepository;
import net.aouchar.demoescqrsaxon.query.repository.OperationRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private OperationRepository operationRepository;

    public AccountQueryHandler(AccountRepository accountRepository, OperationRepository operationRepository) {
        this.operationRepository = operationRepository;
        this.accountRepository = accountRepository;
    }
    @QueryHandler
    public List<Account> on(GetAllAccountsQuery query){
        return accountRepository.findAll();
    }

    @QueryHandler
    public AccountStatementResponseDTO on(GetAccountStatementQuery query){
        Account account = accountRepository.findById(query.getAccountId()).get();
        List<AccountOperation> operations = operationRepository.findByAccountId(query.getAccountId());
        return new AccountStatementResponseDTO(account, operations);
    }

    @QueryHandler
    public AccountOperation on(WatchEventQuery query){
        return AccountOperation.builder().build();
    }
}
