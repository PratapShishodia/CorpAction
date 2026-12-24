package com.corpAction.security_service.service;

import com.corpAction.security_service.model.dto.request.CompanyRequestDTO;
import com.corpAction.security_service.model.dto.response.CompanyResponseDTO;

import java.util.UUID;

public interface CompanyService {
    CompanyResponseDTO createCompany(CompanyRequestDTO companyRequestDTO);
    CompanyResponseDTO getCompany(UUID companyId);
}
