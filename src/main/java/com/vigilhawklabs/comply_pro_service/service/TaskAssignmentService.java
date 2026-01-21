package com.vigilhawklabs.comply_pro_service.service;

import com.vigilhawklabs.comply_pro_service.dto.*;
import com.vigilhawklabs.comply_pro_service.model.*;
import com.vigilhawklabs.comply_pro_service.repository.TaskAssignmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;
import java.util.UUID;

@Service
public class TaskAssignmentService {

    private final TaskAssignmentRepository repository;

    public TaskAssignmentService(TaskAssignmentRepository repository) {
        this.repository = repository;
    }

    /* ---------- CREATE SINGLE ---------- */

    public TaskAssignment createSingle(CreateTaskAssignmentRequest req) {

        TaskAssignment ta = new TaskAssignment();
        ta.setEntityId(req.entityId);
        ta.setPrincipalType(req.principalType);
        ta.setPrincipalId(req.principalId);
        ta.setLevel(req.level != null ? req.level : 0);
        ta.setSequence(req.sequence != null ? req.sequence : 0);
        ta.setExecutionMode(
                req.executionMode != null
                        ? req.executionMode
                        : ExecutionMode.ALL_AT_ONCE
        );
        ta.setTenantId(req.tenantId);
        ta.setStatus(ApprovalStatus.PENDING);
        ta.setActive(true);

        return repository.save(ta);
    }

    /* ---------- CREATE WORKFLOW (BULK) ---------- */

    @Transactional
    public List<TaskAssignment> createWorkflow(CreateWorkflowRequest req) {

        List<TaskAssignment> result = new ArrayList<>();

        for (CreateWorkflowRequest.LevelRequest levelReq : req.levels) {

            boolean active =
                    req.executionMode == ExecutionMode.ALL_AT_ONCE
                            || levelReq.level == 0;

            for (CreateWorkflowRequest.AssignmentRequest ar
                    : levelReq.assignments) {

                TaskAssignment ta = new TaskAssignment();
                ta.setEntityId(req.entityId);
                ta.setTenantId(req.tenantId);
                ta.setExecutionMode(req.executionMode);
                ta.setLevel(levelReq.level);
                ta.setSequence(ar.sequence);
                ta.setPrincipalType(ar.principalType);
                ta.setPrincipalId(ar.principalId);
                ta.setStatus(ApprovalStatus.PENDING);
                ta.setActive(active);

                result.add(ta);
            }
        }

        return repository.saveAll(result);
    }

    /* ---------- GET WORKFLOW (UI VIEW) ---------- */

    public WorkflowViewDto getWorkflow(UUID entityId) {

        List<TaskAssignment> all =
                repository.findByEntityId(entityId);

        if (all.isEmpty()) {
            throw new RuntimeException("No workflow found for entity");
        }

        WorkflowViewDto workflow = new WorkflowViewDto();
        workflow.entityId = entityId;
        workflow.executionMode = all.get(0).getExecutionMode();

        Map<Integer, List<TaskAssignment>> grouped =
                all.stream()
                        .collect(Collectors.groupingBy(
                                TaskAssignment::getLevel,
                                TreeMap::new,
                                Collectors.toList()
                        ));

        workflow.levels = grouped.entrySet().stream()
                .map(entry -> {
                    LevelViewDto levelDto = new LevelViewDto();
                    levelDto.level = entry.getKey();
                    levelDto.assignments = entry.getValue().stream()
                            .sorted(Comparator.comparing(TaskAssignment::getSequence))
                            .map(AssignmentViewDto::from)
                            .toList();
                    return levelDto;
                })
                .toList();

        return workflow;
    }

    /* ---------- OTHER ---------- */

    public List<TaskAssignment> getByTenant(String tenantId) {
        return repository.findByTenantId(tenantId);
    }

    public void deactivate(UUID id) {
        TaskAssignment ta = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("TaskAssignment not found"));

        ta.setActive(false);
        repository.save(ta);
    }
}
