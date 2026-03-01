package tn.esprit.esprit_market.modules.administration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.esprit_market.modules.store.entity.Product;

@Repository
public interface AdminProductRepository extends JpaRepository<Product, Long> {
}
