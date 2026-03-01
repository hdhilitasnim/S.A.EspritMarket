package tn.esprit.esprit_market.modules.administration.Service.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.esprit_market.modules.administration.Repository.AdminCategoryRepository;
import tn.esprit.esprit_market.modules.administration.dto.store.AdminCategoryDTO;
import tn.esprit.esprit_market.modules.store.entity.Category;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminCategoryService {

    @Autowired
    private AdminCategoryRepository categoryRepository;

    public List<AdminCategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public AdminCategoryDTO createCategory(AdminCategoryDTO dto) {
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setType(dto.getType());

        return mapToDTO(categoryRepository.save(category));
    }

    public AdminCategoryDTO updateCategory(Long id, AdminCategoryDTO dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setType(dto.getType());
        return mapToDTO(categoryRepository.save(category));
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    private AdminCategoryDTO mapToDTO(Category category) {
        AdminCategoryDTO dto = new AdminCategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        dto.setType(category.getType());
        return dto;
    }
}
