package tn.esprit.esprit_market.modules.administration.dto.store;

import lombok.Data;
import tn.esprit.esprit_market.modules.store.enums.CategoryType;

@Data
public class AdminCategoryDTO {
    private Long id;
    private String name;
    private String description;
    private CategoryType type;
}
