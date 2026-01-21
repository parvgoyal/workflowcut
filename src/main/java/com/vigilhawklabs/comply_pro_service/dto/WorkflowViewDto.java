package com.vigilhawklabs.comply_pro_service.dto;

import com.vigilhawklabs.comply_pro_service.model.ExecutionMode;

import java.util.List;
import java.util.UUID;

public class WorkflowViewDto {
    public UUID entityId;
    public ExecutionMode executionMode;
    public List<LevelViewDto> levels;
}
