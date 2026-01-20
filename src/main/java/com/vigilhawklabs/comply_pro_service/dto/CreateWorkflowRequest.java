package com.vigilhawklabs.comply_pro_service.dto;

import com.vigilhawklabs.comply_pro_service.model.ExecutionMode;
import com.vigilhawklabs.comply_pro_service.model.PrincipalType;

import java.util.List;
import java.util.UUID;

public class CreateWorkflowRequest {

    public UUID entityId;
    public String tenantId;
    public ExecutionMode executionMode;

    // list of levels
    public List<LevelRequest> levels;

    public static class LevelRequest {
        public Integer level;
        public List<AssignmentRequest> assignments;
    }

    public static class AssignmentRequest {
        public PrincipalType principalType;
        public String principalId;
        public Integer sequence;
    }
}
