package tn.esprit.esprit_market.modules.administration.dto;

import lombok.Data;
import tn.esprit.esprit_market.modules.administration.enums.RuleCategory;

import java.util.Date;
import java.util.Set;

@Data
public class RuleResponseDTO {
    private Long id;
    private String title;
    private String text;
    private RuleCategory category;
    private boolean active;
    private boolean mandatory;
    private Date createdAt;
    private Date updatedAt;
    private Long createdById;  // ID user
    private Set<Long> appliesToStoreIds;  // IDs stores
}

