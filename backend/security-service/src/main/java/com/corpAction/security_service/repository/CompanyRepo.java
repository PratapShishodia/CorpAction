package com.corpAction.security_service.repository;

import com.corpAction.security_service.model.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CompanyRepo extends JpaRepository<Company, UUID> {

    @Query("SELECT c FROM Company c JOIN FETCH c.securityList WHERE c.companyId = :companyId")
    Optional<Company> findByCompanyId(@Param("companyId") UUID companyId);

}
