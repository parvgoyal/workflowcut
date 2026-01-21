package com.vigilhawklabs.comply_pro_service.controller;

import com.vigilhawklabs.comply_pro_service.dto.CreateTaskAssignmentRequest;
import com.vigilhawklabs.comply_pro_service.dto.CreateWorkflowRequest;
import com.vigilhawklabs.comply_pro_service.dto.WorkflowViewDto;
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

    /* ---------- CREATE SINGLE ---------- */

    @PostMapping
    public TaskAssignment createSingle(
            @RequestBody CreateTaskAssignmentRequest req) {
        return service.createSingle(req);
    }

    /* ---------- CREATE WORKFLOW (BULK) ---------- */

    @PostMapping("/bulk")
    public List<TaskAssignment> createWorkflow(
            @RequestBody CreateWorkflowRequest request) {
        return service.createWorkflow(request);
    }

    /* ---------- GET WORKFLOW (UI VIEW) ---------- */

    @GetMapping("/entity/{entityId}/workflow")
    public WorkflowViewDto getWorkflow(
            @PathVariable UUID entityId) {
        return service.getWorkflow(entityId);
    }

    /* ---------- GET BY TENANT ---------- */

    @GetMapping("/tenant/{tenantId}")
    public List<TaskAssignment> getByTenant(
            @PathVariable String tenantId) {
        return service.getByTenant(tenantId);
    }

    /* ---------- DEACTIVATE ---------- */

    @PutMapping("/{id}/deactivate")
    public void deactivate(@PathVariable UUID id) {
        service.deactivate(id);
    }
}
