package tn.esprit.esprit_market.modules.administration.dto.store;

import lombok.Data;
import java.util.Date;

@Data
public class AdminProductDTO {
    private Long id;
    private String name;
    private String description;
    private double price;
    private int stock;
    private boolean active;
    private Date createdAt;
    private Long storeId;
    private Long categoryId;
}
