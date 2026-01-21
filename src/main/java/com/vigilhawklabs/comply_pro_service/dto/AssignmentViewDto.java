package com.vigilhawklabs.comply_pro_service.dto;

import com.vigilhawklabs.comply_pro_service.model.*;

import java.time.LocalDateTime;

public class AssignmentViewDto {

    public PrincipalType principalType;
    public String principalId;
    public Integer sequence;
    public Integer level;
    public ExecutionMode executionMode;

    public ApprovalStatus status;
    public String approvedBy;
    public LocalDateTime approvedAt;
    public String rejectedReason;

    public String tenantId;
    public boolean active;

    public static AssignmentViewDto from(TaskAssignment ta) {
        AssignmentViewDto dto = new AssignmentViewDto();
        dto.principalType = ta.getPrincipalType();
        dto.principalId = ta.getPrincipalId();
        dto.sequence = ta.getSequence();
        dto.level = ta.getLevel();
        dto.executionMode = ta.getExecutionMode();
        dto.status = ta.getStatus();
        dto.approvedBy = ta.getApprovedBy();
        dto.approvedAt = ta.getApprovedAt();
        dto.rejectedReason = ta.getRejectedReason();
        dto.tenantId = ta.getTenantId();
        dto.active = ta.isActive();
        return dto;
    }
}
