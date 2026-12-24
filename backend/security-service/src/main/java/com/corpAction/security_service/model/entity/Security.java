package com.corpAction.security_service.model.entity;

import com.corpAction.security_service.model.enums.SecurityStatus;
import com.corpAction.security_service.model.enums.SecurityType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Security {
    @Id
    private UUID securityId;
    @Column(unique = true,nullable = false)
    private String ISIN;
    @Column(unique = true,nullable = false)
    private String ticker;
    @Column(nullable = false)
    private String currency;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SecurityType securityType;
    @Enumerated(EnumType.STRING)
    private SecurityStatus securityStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "companyId")
    private Company company;

    @PrePersist
    public void prePersist() {
        this.securityId = UUID.randomUUID();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.securityStatus = SecurityStatus.ACTIVE;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
