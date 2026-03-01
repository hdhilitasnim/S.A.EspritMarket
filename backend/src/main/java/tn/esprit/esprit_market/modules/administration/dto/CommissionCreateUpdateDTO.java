package tn.esprit.esprit_market.modules.administration.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CommissionCreateUpdateDTO {
    @Positive(message = "Rate must be positive")
    private double rate;

    @Positive(message = "Amount must be positive")
    private double amount;

    @NotNull(message = "Store ID required")
    private Long storeId;  // pour lier à store
}


