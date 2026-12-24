package com.corpAction.security_service.model.dto.response;

import com.corpAction.security_service.model.enums.SecurityStatus;
import com.corpAction.security_service.model.enums.SecurityType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SecurityResponseDTO {
    private UUID securityId;
    private String ISIN;
    private String ticker;
    private String currency;
    private SecurityType securityType;
    private SecurityStatus securityStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
