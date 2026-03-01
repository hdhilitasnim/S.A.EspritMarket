package tn.esprit.esprit_market.modules.administration.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.esprit_market.modules.administration.Service.store.AdminCategoryService;
import tn.esprit.esprit_market.modules.administration.dto.store.AdminCategoryDTO;

import java.util.List;

@RestController
@RequestMapping("/api/admin/categories")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminCategoryController {

    @Autowired
    private AdminCategoryService adminCategoryService;

    @GetMapping
    public ResponseEntity<List<AdminCategoryDTO>> getAllCategories() {
        return ResponseEntity.ok(adminCategoryService.getAllCategories());
    }

    @PostMapping
    public ResponseEntity<AdminCategoryDTO> createCategory(@RequestBody AdminCategoryDTO dto) {
        return new ResponseEntity<>(adminCategoryService.createCategory(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminCategoryDTO> updateCategory(@PathVariable Long id, @RequestBody AdminCategoryDTO dto) {
        return ResponseEntity.ok(adminCategoryService.updateCategory(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        adminCategoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}
