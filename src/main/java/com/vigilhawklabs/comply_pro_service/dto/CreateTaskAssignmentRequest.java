package com.vigilhawklabs.comply_pro_service.dto;

import com.vigilhawklabs.comply_pro_service.model.ExecutionMode;
import com.vigilhawklabs.comply_pro_service.model.PrincipalType;

import java.util.UUID;

public class CreateTaskAssignmentRequest {

    public UUID entityId;
    public PrincipalType principalType;
    public String principalId;
    public Integer level;
    public Integer sequence;
    public ExecutionMode executionMode;
    public String tenantId;
}
