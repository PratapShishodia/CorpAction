package com.corpAction.security_service.model.mapper;

import com.corpAction.security_service.model.dto.request.SecurityRequestDTO;
import com.corpAction.security_service.model.dto.response.SecurityResponseDTO;
import com.corpAction.security_service.model.entity.Security;

public class SecurityDTOMapper {

    public static SecurityResponseDTO toDTO(Security security) {
        return SecurityResponseDTO.builder()
                .securityId(security.getSecurityId())
                .ISIN(security.getISIN())
                .ticker(security.getTicker())
                .currency(security.getCurrency())
                .securityType(security.getSecurityType())
                .securityStatus(security.getSecurityStatus())
                .createdAt(security.getCreatedAt())
                .updatedAt(security.getUpdatedAt())
                .build();
    }

    public static Security toEntity(SecurityRequestDTO requestDTO) {
        return Security.builder()
                .ISIN(requestDTO.getISIN())
                .ticker(requestDTO.getTicker())
                .currency(requestDTO.getCurrency())
                .securityType(requestDTO.getSecurityType())
                .build();
    }
}
