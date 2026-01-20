package com.vigilhawklabs.comply_pro_service.service;

import com.vigilhawklabs.comply_pro_service.model.TaskAssignment;
import com.vigilhawklabs.comply_pro_service.repository.TaskAssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskAssignmentService {

    private final TaskAssignmentRepository repository;

    public TaskAssignmentService(TaskAssignmentRepository repository) {
        this.repository = repository;
    }

    public TaskAssignment create(TaskAssignment assignment) {
        return repository.save(assignment);
    }

    public List<TaskAssignment> getByEntity(UUID entityId) {
        return repository.findByEntityId(entityId);
    }

    public List<TaskAssignment> getByTenant(String tenantId) {
        return repository.findByTenantId(tenantId);
    }

    public void deactivate(UUID id) {
        TaskAssignment ta = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("TaskAssignment not found"));
        ta.setActive(false);
        repository.save(ta);
    }
}
