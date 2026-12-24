package com.corpAction.security_service.controller;

import com.corpAction.security_service.model.dto.request.SecurityRequestDTO;
import com.corpAction.security_service.model.dto.response.SecurityResponseDTO;
import com.corpAction.security_service.service.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/securities")
public class SecurityController {

    private final SecurityService securityService;

    @PostMapping
    public ResponseEntity<SecurityResponseDTO> createSecurity(@RequestBody SecurityRequestDTO securityRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(securityService.createSecurity(securityRequestDTO));
    }

    @GetMapping("/{securityId}")
    public ResponseEntity<List<SecurityResponseDTO>> getSecurity(@RequestParam(defaultValue = "0") int page_num, @RequestParam(defaultValue = "10") int page_size, @PathVariable("securityId") UUID securityId) {
        return ResponseEntity.ok(securityService.getSecurity(page_num, page_size, securityId));
    }

    @GetMapping
    public ResponseEntity<List<SecurityResponseDTO>> getSecurityByISIN(@RequestParam(defaultValue = "0") int page_num, @RequestParam(defaultValue = "10") int page_size, @RequestParam String ISIN) {
        return ResponseEntity.ok(securityService.getSecurityByISIN(page_num, page_size, ISIN));
    }
}
