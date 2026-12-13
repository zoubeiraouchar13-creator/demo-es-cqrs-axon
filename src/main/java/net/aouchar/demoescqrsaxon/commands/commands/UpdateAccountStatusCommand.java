package net.aouchar.demoescqrsaxon.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.aouchar.demoescqrsaxon.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class UpdateAccountStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private AccountStatus status;
}
