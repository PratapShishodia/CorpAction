package com.corpAction.security_service.service;

import com.corpAction.security_service.model.dto.request.SecurityRequestDTO;
import com.corpAction.security_service.model.dto.response.SecurityResponseDTO;

import java.util.List;
import java.util.UUID;

public interface SecurityService {
    SecurityResponseDTO createSecurity(SecurityRequestDTO securityRequestDTO);
    List<SecurityResponseDTO> getSecurity(int page_num,int page_sum,UUID companyId);
    List<SecurityResponseDTO> getSecurityByISIN(int page_num,int page_sum,String ISIN);
}
