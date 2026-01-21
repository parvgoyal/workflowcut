package com.vigilhawklabs.comply_pro_service.dto;

import com.vigilhawklabs.comply_pro_service.model.ExecutionMode;
import com.vigilhawklabs.comply_pro_service.model.PrincipalType;

import java.util.List;
import java.util.UUID;

public class WorkflowResponse {

    public UUID entityId;
    public String tenantId;
    public ExecutionMode executionMode;
    public List<LevelResponse> levels;

    public static class LevelResponse {
        public Integer level;
        public List<AssignmentResponse> assignments;
    }

    public static class AssignmentResponse {
        public PrincipalType principalType;
        public String principalId;
        public Integer sequence;

        public AssignmentResponse(
                PrincipalType principalType,
                String principalId,
                Integer sequence
        ) {
            this.principalType = principalType;
            this.principalId = principalId;
            this.sequence = sequence;
        }
    }
}
