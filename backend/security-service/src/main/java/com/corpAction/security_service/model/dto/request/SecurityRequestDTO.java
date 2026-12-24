package com.corpAction.security_service.model.dto.request;

import com.corpAction.security_service.model.enums.SecurityType;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SecurityRequestDTO {
    @NotEmpty(message = "ISIN is required")
    private String ISIN;
    @NotEmpty(message = "Ticker is required")
    private String ticker;
    @NotEmpty(message = "Currency is required")
    private String currency;
    @NotNull(message = "Security Type is Required")
    private SecurityType securityType;
    @NotEmpty(message = "Company ID is Required")
    private UUID companyId;
}
