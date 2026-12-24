package com.corpAction.security_service.controller;

import com.corpAction.security_service.model.dto.request.CompanyRequestDTO;
import com.corpAction.security_service.model.dto.response.CompanyResponseDTO;
import com.corpAction.security_service.service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping
    public ResponseEntity<CompanyResponseDTO> createSecurity(@Valid @RequestBody CompanyRequestDTO requestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.createCompany(requestDTO));
    }

    @GetMapping("/{companyId}")
    public ResponseEntity<CompanyResponseDTO> getSecurity(@PathVariable("companyId") UUID companyId){
        return ResponseEntity.status(HttpStatus.OK).body(companyService.getCompany(companyId));
    }
}
