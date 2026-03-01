package tn.esprit.esprit_market.modules.administration.Service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.esprit_market.modules.administration.dto.CommissionCreateUpdateDTO;
import tn.esprit.esprit_market.modules.administration.dto.CommissionResponseDTO;
import tn.esprit.esprit_market.modules.administration.entity.Commission;
import tn.esprit.esprit_market.modules.administration.Repository.CommissionRepository;
import tn.esprit.esprit_market.modules.administration.Repository.StoreRepository;
import tn.esprit.esprit_market.modules.administration.entity.FinancialReport;
import tn.esprit.esprit_market.modules.store.entity.Store;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommissionService {

    @Autowired
    private CommissionRepository commissionRepository;

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private ModelMapper modelMapper;

    // CREATE
    public CommissionResponseDTO createCommission(CommissionCreateUpdateDTO dto) {
        Commission commission = new Commission();
        commission.setRate(dto.getRate());
        commission.setAmount(dto.getAmount());

        Store store = storeRepository.findById(dto.getStoreId())
                .orElseThrow(() -> new RuntimeException("Store not found with id: " + dto.getStoreId()));
        commission.setStore(store);

        commission = commissionRepository.save(commission);

        return mapToResponseDTO(commission);
    }

    // READ ALL
    public List<CommissionResponseDTO> getAllCommissions() {
        return commissionRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // READ ONE
    public CommissionResponseDTO getCommissionById(Long id) {
        Commission commission = commissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commission not found with id: " + id));
        return mapToResponseDTO(commission);
    }

    // UPDATE
    public CommissionResponseDTO updateCommission(Long id, CommissionCreateUpdateDTO dto) {
        Commission commission = commissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commission not found with id: " + id));

        commission.setRate(dto.getRate());
        commission.setAmount(dto.getAmount());

        if (dto.getStoreId() != null) {
            Store store = storeRepository.findById(dto.getStoreId())
                    .orElseThrow(() -> new RuntimeException("Store not found with id: " + dto.getStoreId()));
            commission.setStore(store);
        }

        commission = commissionRepository.save(commission);
        return mapToResponseDTO(commission);
    }

    // DELETE
    public void deleteCommission(Long id) {
        Commission commission = commissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commission not found with id: " + id));

        commission.getFinancialReports().forEach(report -> report.setCommission(null));

        commissionRepository.delete(commission);
    }

    private CommissionResponseDTO mapToResponseDTO(Commission commission) {
        CommissionResponseDTO dto = modelMapper.map(commission, CommissionResponseDTO.class);
        dto.setStoreId(commission.getStore() != null ? commission.getStore().getId() : null);

        dto.setFinancialReportIds(
                commission.getFinancialReports().stream()
                        .map(FinancialReport::getId)
                        .collect(Collectors.toList()));

        return dto;
    }
}
