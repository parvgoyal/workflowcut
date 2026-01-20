package com.vigilhawklabs.comply_pro_service.repository;

import com.vigilhawklabs.comply_pro_service.model.TaskAssignmentAudit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskAssignmentAuditRepository
        extends JpaRepository<TaskAssignmentAudit, UUID> {
}
