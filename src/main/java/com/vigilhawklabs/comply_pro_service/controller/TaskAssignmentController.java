package com.vigilhawklabs.comply_pro_service.controller;

import com.vigilhawklabs.comply_pro_service.dto.CreateTaskAssignmentRequest;
import com.vigilhawklabs.comply_pro_service.dto.CreateWorkflowRequest;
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

    /**
     * Create SINGLE task assignment
     */
    @PostMapping
    public TaskAssignment createSingle(
            @RequestBody CreateTaskAssignmentRequest req) {

        return service.createSingle(req);
    }

    /**
     * Create FULL WORKFLOW (multiple levels + sequences) in one request
     */
    @PostMapping("/bulk")
    public List<TaskAssignment> createWorkflow(
            @RequestBody CreateWorkflowRequest request) {

        return service.createWorkflow(request);
    }

    /**
     * Fetch assignments by entity
     */
    @GetMapping("/entity/{entityId}")
    public List<TaskAssignment> getByEntity(
            @PathVariable UUID entityId) {

        return service.getByEntity(entityId);
    }

    /**
     * Fetch assignments by tenant
     */
    @GetMapping("/tenant/{tenantId}")
    public List<TaskAssignment> getByTenant(
            @PathVariable String tenantId) {

        return service.getByTenant(tenantId);
    }

    /**
     * Deactivate assignment
     */
    @PutMapping("/{id}/deactivate")
    public void deactivate(@PathVariable UUID id) {
        service.deactivate(id);
    }
}
