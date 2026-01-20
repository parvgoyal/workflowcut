package com.vigilhawklabs.comply_pro_service.controller;

import com.vigilhawklabs.comply_pro_service.dto.ApprovalResponse;
import com.vigilhawklabs.comply_pro_service.model.TaskAssignment;
import com.vigilhawklabs.comply_pro_service.service.TaskApprovalService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/task-approvals")
public class TaskApprovalController {

    private final TaskApprovalService service;

    public TaskApprovalController(TaskApprovalService service) {
        this.service = service;
    }

    @PostMapping("/{id}/approve")
    public ApprovalResponse approve(@PathVariable UUID id,
                                    @RequestParam String userId) {

        TaskAssignment ta = service.approve(id, userId);

        return new ApprovalResponse(
                "Task assignment approved successfully",
                ta.getTaskAssignmentId(),
                ta.getApprovedBy(),
                ta.getStatus()
        );
    }
}
