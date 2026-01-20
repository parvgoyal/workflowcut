package com.vigilhawklabs.comply_pro_service.repository;

import com.vigilhawklabs.comply_pro_service.model.TaskAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaskAssignmentRepository
        extends JpaRepository<TaskAssignment, UUID> {

    List<TaskAssignment> findByEntityId(UUID entityId);

    List<TaskAssignment> findByTenantId(String tenantId);

    List<TaskAssignment> findByEntityIdAndLevel(UUID entityId, Integer level);
}
