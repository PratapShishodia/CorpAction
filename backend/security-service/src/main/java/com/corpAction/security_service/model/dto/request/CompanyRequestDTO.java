package com.corpAction.security_service.model.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyRequestDTO {
    @NotEmpty(message = "Company Name is Required")
    private String companyName;
    @NotEmpty(message = "Company Code is Required")
    private String countryCode;
    @NotEmpty(message = "Domicile is Required")
    private String domicile;
}
