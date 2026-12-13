package net.aouchar.demoescqrsaxon.query.repository;

import net.aouchar.demoescqrsaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
