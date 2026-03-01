package tn.esprit.esprit_market.modules.administration.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.esprit_market.modules.administration.dto.RuleCreateUpdateDTO;
import tn.esprit.esprit_market.modules.administration.dto.RuleResponseDTO;
import tn.esprit.esprit_market.modules.administration.Service.RuleService;

import java.util.List;

@RestController
@RequestMapping("/api/admin/rules")
public class RuleController {

    @Autowired
    private RuleService ruleService;

    @PostMapping
    public ResponseEntity<RuleResponseDTO> createRule(@Valid @RequestBody RuleCreateUpdateDTO dto) {
        return new ResponseEntity<>(ruleService.createRule(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RuleResponseDTO>> getAllRules() {
        return ResponseEntity.ok(ruleService.getAllRules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RuleResponseDTO> getRuleById(@PathVariable Long id) {
        return ResponseEntity.ok(ruleService.getRuleById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RuleResponseDTO> updateRule(@PathVariable Long id, @Valid @RequestBody RuleCreateUpdateDTO dto) {
        return ResponseEntity.ok(ruleService.updateRule(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRule(@PathVariable Long id) {
        ruleService.deleteRule(id);
        return ResponseEntity.noContent().build();
    }
}


