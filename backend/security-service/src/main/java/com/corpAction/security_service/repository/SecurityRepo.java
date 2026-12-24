package com.corpAction.security_service.repository;

import com.corpAction.security_service.model.entity.Security;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SecurityRepo extends JpaRepository<Security, UUID> {

    @Query("SELECT s FROM Security s WHERE s.ISIN = :ISIN")
    Page<Security> findByISIN(Pageable pageable,@Param("ISIN") String ISIN);
    Page<Security> findByCompanyCompanyId(Pageable pageable, UUID companyId);
}
