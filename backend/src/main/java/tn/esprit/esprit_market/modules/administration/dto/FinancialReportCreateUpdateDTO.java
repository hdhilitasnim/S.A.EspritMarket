package tn.esprit.esprit_market.modules.administration.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class FinancialReportCreateUpdateDTO {
    @NotNull(message = "Revenue required")
    private double revenue;

    @NotNull(message = "Commission amount required")
    private double commissionAmount;

    @NotNull(message = "Net required")
    private double net;

    @NotNull(message = "Date required")
    private Date date;

    private Long commissionId;  // pour lier à commission
}



