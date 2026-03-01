package tn.esprit.esprit_market.modules.administration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.esprit_market.modules.administration.entity.Commission;

import java.util.List;

public interface CommissionRepository extends JpaRepository<Commission, Long> {
    // Ex. : commissions par store
    List<Commission> findByStoreId(Long storeId);
}

