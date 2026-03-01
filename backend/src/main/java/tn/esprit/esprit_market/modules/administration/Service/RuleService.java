package tn.esprit.esprit_market.modules.administration.Service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import tn.esprit.esprit_market.modules.administration.dto.RuleCreateUpdateDTO;
import tn.esprit.esprit_market.modules.administration.dto.RuleResponseDTO;
import tn.esprit.esprit_market.modules.administration.entity.Rule;
import tn.esprit.esprit_market.modules.administration.Repository.RuleRepository;
import tn.esprit.esprit_market.modules.store.entity.Store;
import tn.esprit.esprit_market.modules.user.entity.User;
import tn.esprit.esprit_market.modules.administration.Repository.StoreRepository;
import tn.esprit.esprit_market.modules.user.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RuleService {

    @Autowired
    private RuleRepository ruleRepository;

    @Autowired
    private StoreRepository storeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    // CREATE
    public RuleResponseDTO createRule(RuleCreateUpdateDTO dto) {
        Rule rule = modelMapper.map(dto, Rule.class);

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User admin = userRepository.findByEmail(username).orElseThrow(() -> new RuntimeException("User not found"));
        rule.setCreatedBy(admin);

        if (dto.getStoreIds() != null) {
            for (Long storeId : dto.getStoreIds()) {
                Store store = storeRepository.findById(storeId)
                        .orElseThrow(() -> new RuntimeException("Store not found"));
                rule.getAppliesTo().add(store);
            }
        }

        rule = ruleRepository.save(rule);
        return modelMapper.map(rule, RuleResponseDTO.class);
    }

    // READ all
    public List<RuleResponseDTO> getAllRules() {
        return ruleRepository.findAll().stream()
                .map(rule -> {
                    RuleResponseDTO response = modelMapper.map(rule, RuleResponseDTO.class);
                    response.setCreatedById(rule.getCreatedBy().getId());
                    response.setAppliesToStoreIds(
                            rule.getAppliesTo().stream().map(Store::getId).collect(Collectors.toSet()));
                    return response;
                })
                .collect(Collectors.toList());
    }

    // READ one
    public RuleResponseDTO getRuleById(Long id) {
        Rule rule = ruleRepository.findById(id).orElseThrow(() -> new RuntimeException("Rule not found"));
        RuleResponseDTO response = modelMapper.map(rule, RuleResponseDTO.class);
        response.setCreatedById(rule.getCreatedBy().getId());
        response.setAppliesToStoreIds(rule.getAppliesTo().stream().map(Store::getId).collect(Collectors.toSet()));
        return response;
    }

    // UPDATE
    public RuleResponseDTO updateRule(Long id, RuleCreateUpdateDTO dto) {
        Rule rule = ruleRepository.findById(id).orElseThrow(() -> new RuntimeException("Rule not found"));
        modelMapper.map(dto, rule);

        rule.getAppliesTo().clear();
        if (dto.getStoreIds() != null) {
            for (Long storeId : dto.getStoreIds()) {
                Store store = storeRepository.findById(storeId)
                        .orElseThrow(() -> new RuntimeException("Store not found"));
                rule.getAppliesTo().add(store);
            }
        }

        rule = ruleRepository.save(rule);
        return getRuleById(id);
    }

    // DELETE
    public void deleteRule(Long id) {
        Rule rule = ruleRepository.findById(id).orElseThrow(() -> new RuntimeException("Rule not found"));
        rule.getAppliesTo().clear();
        ruleRepository.delete(rule);
    }
}
