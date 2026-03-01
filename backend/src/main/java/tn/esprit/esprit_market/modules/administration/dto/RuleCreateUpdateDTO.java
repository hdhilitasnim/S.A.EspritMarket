package tn.esprit.esprit_market.modules.administration.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import tn.esprit.esprit_market.modules.administration.enums.RuleCategory;

import java.util.Set;

@Data
public class RuleCreateUpdateDTO {
    @NotBlank(message = "Title is required")
    private String title;

    private String text;

    @NotNull(message = "Category is required")
    private RuleCategory category;

    private boolean active = true;

    private boolean mandatory;

    // IDs pour lier à stores (pas entités complètes)
    private Set<Long> storeIds;

    // ID pour createdBy (auto-géré par service si logged-in)
}


