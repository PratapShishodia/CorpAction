package com.corpAction.security_service.model.mapper;

import com.corpAction.security_service.model.dto.request.CompanyRequestDTO;
import com.corpAction.security_service.model.dto.response.CompanyResponseDTO;
import com.corpAction.security_service.model.entity.Company;

public class CompanyDTOMapper {

    public static CompanyResponseDTO toDTO(Company company) {
        return CompanyResponseDTO.builder()
                .companyId(company.getCompanyId())
                .companyName(company.getCompanyName())
                .countryCode(company.getCountryCode())
                .domicile(company.getDomicile())
                .companyStatus(company.getCompanyStatus())
                .createdAt(company.getCreatedAt())
                .updatedAt(company.getUpdatedAt())
                .build();
    }

    public static Company toEntity(CompanyRequestDTO requestDTO) {
        return Company.builder()
                .companyName(requestDTO.getCompanyName())
                .countryCode(requestDTO.getCountryCode())
                .domicile(requestDTO.getDomicile())
                .build();
    }
}
