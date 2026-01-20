package com.vigilhawklabs.comply_pro_service.controller;

import com.vigilhawklabs.comply_pro_service.dto.CreateTaskAssignmentRequest;
import com.vigilhawklabs.comply_pro_service.model.TaskAssignment;
import com.vigilhawklabs.comply_pro_service.service.TaskAssignmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task-assignments")
public class TaskAssignmentController {

    private final TaskAssignmentService service;

    public TaskAssignmentController(TaskAssignmentService service) {
        this.service = service;
    }

    @PostMapping
    public TaskAssignment create(@RequestBody CreateTaskAssignmentRequest req) {

        TaskAssignment ta = new TaskAssignment();
        ta.setEntityId(req.entityId);
        ta.setPrincipalType(req.principalType);
        ta.setPrincipalId(req.principalId);
        ta.setLevel(req.level != null ? req.level : 0);
        ta.setSequence(req.sequence != null ? req.sequence : 0);
        ta.setExecutionMode(
                req.executionMode != null
                        ? req.executionMode
                        : ta.getExecutionMode()
        );
        ta.setTenantId(req.tenantId);
        ta.setActive(true);

        return service.create(ta);
    }

    @GetMapping("/entity/{entityId}")
    public List<TaskAssignment> getByEntity(@PathVariable UUID entityId) {
        return service.getByEntity(entityId);
    }

    @GetMapping("/tenant/{tenantId}")
    public List<TaskAssignment> getByTenant(@PathVariable String tenantId) {
        return service.getByTenant(tenantId);
    }

    @PutMapping("/{id}/deactivate")
    public void deactivate(@PathVariable UUID id) {
        service.deactivate(id);
    }
}
