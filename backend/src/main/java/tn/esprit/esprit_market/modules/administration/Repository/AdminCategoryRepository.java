package tn.esprit.esprit_market.modules.administration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.esprit_market.modules.store.entity.Category;

@Repository
public interface AdminCategoryRepository extends JpaRepository<Category, Long> {
}
