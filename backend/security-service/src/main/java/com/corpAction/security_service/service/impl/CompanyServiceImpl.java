package com.corpAction.security_service.service.impl;

import com.corpAction.exception.exception.ResourceNotFoundException;
import com.corpAction.security_service.model.dto.request.CompanyRequestDTO;
import com.corpAction.security_service.model.dto.response.CompanyResponseDTO;
import com.corpAction.security_service.model.entity.Company;
import com.corpAction.security_service.model.mapper.CompanyDTOMapper;
import com.corpAction.security_service.model.mapper.SecurityDTOMapper;
import com.corpAction.security_service.repository.CompanyRepo;
import com.corpAction.security_service.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepo companyRepo;

    @Override
    @Transactional
    public CompanyResponseDTO createCompany(CompanyRequestDTO companyRequestDTO) {
        Company company = CompanyDTOMapper.toEntity(companyRequestDTO);
        return CompanyDTOMapper.toDTO(companyRepo.save(company));
    }

    @Override
    @Transactional
    public CompanyResponseDTO getCompany(UUID companyId) {
        Company company = companyRepo.findByCompanyId(companyId).orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + companyId));
        CompanyResponseDTO companyResponseDTO = CompanyDTOMapper.toDTO(company);
        companyResponseDTO.setSecurityList(company.getSecurityList().stream().map(SecurityDTOMapper::toDTO).toList());
        return companyResponseDTO;
    }
}
