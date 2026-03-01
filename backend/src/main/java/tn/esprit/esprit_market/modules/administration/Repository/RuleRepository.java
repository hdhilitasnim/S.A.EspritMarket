package tn.esprit.esprit_market.modules.administration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.esprit_market.modules.administration.entity.Rule;

import java.util.List;

public interface RuleRepository extends JpaRepository<Rule, Long> {
    // Custom query ex. : règles actives
    List<Rule> findByActiveTrue();
}

