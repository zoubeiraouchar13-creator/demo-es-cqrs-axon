package net.aouchar.demoescqrsaxon.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.aouchar.demoescqrsaxon.enums.OperationType;

import java.time.Instant;
import java.util.Date;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class AccountOperation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Instant date;
    private double amount;
    @Enumerated(EnumType.STRING)
    private OperationType type;
    private String currency;
    @ManyToOne
    private Account account;
}
