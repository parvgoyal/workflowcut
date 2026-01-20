package com.vigilhawklabs.comply_pro_service.dto;

import com.vigilhawklabs.comply_pro_service.model.ApprovalStatus;

import java.util.UUID;

public class ApprovalResponse {

    public String message;
    public UUID taskAssignmentId;
    public String approvedBy;
    public ApprovalStatus status;

    public ApprovalResponse(String message,
                            UUID taskAssignmentId,
                            String approvedBy,
                            ApprovalStatus status) {
        this.message = message;
        this.taskAssignmentId = taskAssignmentId;
        this.approvedBy = approvedBy;
        this.status = status;
    }
}
