package com.corpAction.security_service.model.dto.response;

import com.corpAction.security_service.model.enums.CompanyStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyResponseDTO {
    private UUID companyId;
    private String companyName;
    private String countryCode;
    private String domicile;
    private CompanyStatus companyStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<SecurityResponseDTO> securityList;
}
