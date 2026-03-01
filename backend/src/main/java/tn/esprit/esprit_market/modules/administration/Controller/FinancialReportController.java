package tn.esprit.esprit_market.modules.administration.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.esprit_market.modules.administration.dto.FinancialReportCreateUpdateDTO;
import tn.esprit.esprit_market.modules.administration.dto.FinancialReportResponseDTO;
import tn.esprit.esprit_market.modules.administration.Service.FinancialReportService;

import java.util.List;

@RestController
@RequestMapping("/api/admin/financial-reports")
public class FinancialReportController {

    @Autowired
    private FinancialReportService financialReportService;

    // CREATE
    @PostMapping
    public ResponseEntity<FinancialReportResponseDTO> createFinancialReport(
            @Valid @RequestBody FinancialReportCreateUpdateDTO dto) {
        FinancialReportResponseDTO created = financialReportService.createFinancialReport(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<FinancialReportResponseDTO>> getAllFinancialReports() {
        return ResponseEntity.ok(financialReportService.getAllFinancialReports());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<FinancialReportResponseDTO> getFinancialReportById(@PathVariable Long id) {
        return ResponseEntity.ok(financialReportService.getFinancialReportById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<FinancialReportResponseDTO> updateFinancialReport(
            @PathVariable Long id,
            @Valid @RequestBody FinancialReportCreateUpdateDTO dto) {
        return ResponseEntity.ok(financialReportService.updateFinancialReport(id, dto));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFinancialReport(@PathVariable Long id) {
        financialReportService.deleteFinancialReport(id);
        return ResponseEntity.noContent().build();
    }
}
