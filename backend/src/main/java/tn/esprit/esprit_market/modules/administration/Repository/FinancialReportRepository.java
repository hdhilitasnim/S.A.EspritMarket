package tn.esprit.esprit_market.modules.administration.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.esprit_market.modules.administration.entity.FinancialReport;

import java.util.List;

public interface FinancialReportRepository extends JpaRepository<FinancialReport, Long> {
    // Ex. : rapports par commission
    List<FinancialReport> findByCommissionId(Long commissionId);
}

