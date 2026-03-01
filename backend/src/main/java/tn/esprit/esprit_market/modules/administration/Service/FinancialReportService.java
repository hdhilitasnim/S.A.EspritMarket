package tn.esprit.esprit_market.modules.administration.Service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.esprit_market.modules.administration.dto.FinancialReportCreateUpdateDTO;
import tn.esprit.esprit_market.modules.administration.dto.FinancialReportResponseDTO;
import tn.esprit.esprit_market.modules.administration.entity.Commission;
import tn.esprit.esprit_market.modules.administration.entity.FinancialReport;
import tn.esprit.esprit_market.modules.administration.Repository.CommissionRepository;
import tn.esprit.esprit_market.modules.administration.Repository.FinancialReportRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FinancialReportService {

    @Autowired
    private FinancialReportRepository financialReportRepository;

    @Autowired
    private CommissionRepository commissionRepository;

    @Autowired
    private ModelMapper modelMapper;

    // CREATE
    public FinancialReportResponseDTO createFinancialReport(FinancialReportCreateUpdateDTO dto) {
        FinancialReport report = new FinancialReport();
        report.setRevenue(dto.getRevenue());
        report.setCommissionAmount(dto.getCommissionAmount());
        report.setNet(dto.getNet());
        report.setDate(dto.getDate());

        // Lier à la Commission
        if (dto.getCommissionId() != null) {
            Commission commission = commissionRepository.findById(dto.getCommissionId())
                    .orElseThrow(() -> new RuntimeException("Commission not found with id: " + dto.getCommissionId()));
            report.setCommission(commission);
        }

        report = financialReportRepository.save(report);
        return mapToResponseDTO(report);
    }

    // READ ALL
    public List<FinancialReportResponseDTO> getAllFinancialReports() {
        return financialReportRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // READ ONE
    public FinancialReportResponseDTO getFinancialReportById(Long id) {
        FinancialReport report = financialReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FinancialReport not found with id: " + id));
        return mapToResponseDTO(report);
    }

    // UPDATE
    public FinancialReportResponseDTO updateFinancialReport(Long id, FinancialReportCreateUpdateDTO dto) {
        FinancialReport report = financialReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FinancialReport not found with id: " + id));

        report.setRevenue(dto.getRevenue());
        report.setCommissionAmount(dto.getCommissionAmount());
        report.setNet(dto.getNet());
        report.setDate(dto.getDate());

        // Mise à jour de la commission si changée
        if (dto.getCommissionId() != null) {
            Commission commission = commissionRepository.findById(dto.getCommissionId())
                    .orElseThrow(() -> new RuntimeException("Commission not found"));
            report.setCommission(commission);
        }

        report = financialReportRepository.save(report);
        return mapToResponseDTO(report);
    }

    // DELETE
    public void deleteFinancialReport(Long id) {
        FinancialReport report = financialReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FinancialReport not found with id: " + id));

        // Dissocier de la commission si besoin
        if (report.getCommission() != null) {
            report.setCommission(null);
        }

        financialReportRepository.delete(report);
    }

    private FinancialReportResponseDTO mapToResponseDTO(FinancialReport report) {
        FinancialReportResponseDTO dto = new FinancialReportResponseDTO();
        dto.setId(report.getId());
        dto.setRevenue(report.getRevenue());
        dto.setCommissionAmount(report.getCommissionAmount());
        dto.setNet(report.getNet());
        dto.setDate(report.getDate());
        // Handling generatedAt if available, else null
        dto.setCommissionId(report.getCommission() != null ? report.getCommission().getId() : null);
        return dto;
    }
}
