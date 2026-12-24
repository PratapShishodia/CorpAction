package com.corpAction.security_service.service.impl;

import com.corpAction.exception.exception.ResourceNotFoundException;
import com.corpAction.security_service.model.dto.request.SecurityRequestDTO;
import com.corpAction.security_service.model.dto.response.SecurityResponseDTO;
import com.corpAction.security_service.model.entity.Security;
import com.corpAction.security_service.model.mapper.SecurityDTOMapper;
import com.corpAction.security_service.repository.CompanyRepo;
import com.corpAction.security_service.repository.SecurityRepo;
import com.corpAction.security_service.service.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SecurityServiceImpl implements SecurityService {

    private final SecurityRepo securityRepo;
    private final CompanyRepo companyRepo;

    @Override
    @Transactional
    public SecurityResponseDTO createSecurity(SecurityRequestDTO securityRequestDTO) {
        Security security = SecurityDTOMapper.toEntity(securityRequestDTO);
        security.setCompany(companyRepo.findByCompanyId(securityRequestDTO.getCompanyId()).orElseThrow(()->new ResourceNotFoundException("Company Not Found with id: "+securityRequestDTO.getCompanyId())));
        return SecurityDTOMapper.toDTO(securityRepo.save(security));
    }

    @Override
    public List<SecurityResponseDTO> getSecurity(int page_num, int page_sum, UUID companyId) {
        Pageable pageable = PageRequest.of(page_num, page_sum);
        Page<Security> securityPage = securityRepo.findByCompanyCompanyId(pageable, companyId);
        List<Security> securityList = securityPage.getContent();
        return securityList.stream().map(SecurityDTOMapper::toDTO).toList();
    }

    @Override
    public List<SecurityResponseDTO> getSecurityByISIN(int page_num, int page_sum, String ISIN) {
        Pageable pageable = PageRequest.of(page_num, page_sum);
        Page<Security> securityPage = securityRepo.findByISIN(pageable, ISIN);
        List<Security> securityList = securityPage.getContent();
        return securityList.stream().map(SecurityDTOMapper::toDTO).toList();
    }


}
