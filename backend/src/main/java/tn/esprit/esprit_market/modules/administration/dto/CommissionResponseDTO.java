package tn.esprit.esprit_market.modules.administration.dto;

import lombok.Data;

import java.util.List;

@Data
public class CommissionResponseDTO {
    private Long id;
    private double rate;
    private double amount;
    private Long storeId;
    private List<Long> financialReportIds;  // IDs rapports
}

