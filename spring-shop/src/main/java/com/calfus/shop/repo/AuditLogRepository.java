package com.calfus.shop.repo;

import com.calfus.shop.entity.AuditLog;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    @Query("select a from AuditLog a where a.entityId = :entityId order by a.id")
    List<AuditLog> findHistory(long entityId);
}
