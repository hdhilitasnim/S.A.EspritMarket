package tn.esprit.esprit_market.modules.administration.dto;

import lombok.Data;

import java.util.Date;

@Data
public class FinancialReportResponseDTO {
    private Long id;
    private double revenue;
    private double commissionAmount;
    private double net;
    private Date date;
    private Date generatedAt;
    private Long commissionId;
}


