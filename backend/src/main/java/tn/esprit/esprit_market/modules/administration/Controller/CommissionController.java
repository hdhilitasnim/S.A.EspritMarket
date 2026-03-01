package tn.esprit.esprit_market.modules.administration.Controller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.esprit_market.modules.administration.dto.CommissionCreateUpdateDTO;
import tn.esprit.esprit_market.modules.administration.dto.CommissionResponseDTO;
import tn.esprit.esprit_market.modules.administration.Service.CommissionService;

import java.util.List;

@RestController
@RequestMapping("/api/admin/commissions")
public class CommissionController {

    @Autowired
    private CommissionService commissionService;

    // CREATE
    @PostMapping
    public ResponseEntity<CommissionResponseDTO> createCommission(
            @Valid @RequestBody CommissionCreateUpdateDTO dto) {
        CommissionResponseDTO created = commissionService.createCommission(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<CommissionResponseDTO>> getAllCommissions() {
        return ResponseEntity.ok(commissionService.getAllCommissions());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<CommissionResponseDTO> getCommissionById(@PathVariable Long id) {
        return ResponseEntity.ok(commissionService.getCommissionById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<CommissionResponseDTO> updateCommission(
            @PathVariable Long id,
            @Valid @RequestBody CommissionCreateUpdateDTO dto) {
        return ResponseEntity.ok(commissionService.updateCommission(id, dto));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommission(@PathVariable Long id) {
        commissionService.deleteCommission(id);
        return ResponseEntity.noContent().build();
    }
}

