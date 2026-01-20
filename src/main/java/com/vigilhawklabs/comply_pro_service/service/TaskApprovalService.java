package com.vigilhawklabs.comply_pro_service.service;

import com.vigilhawklabs.comply_pro_service.model.*;
import com.vigilhawklabs.comply_pro_service.repository.TaskAssignmentAuditRepository;
import com.vigilhawklabs.comply_pro_service.repository.TaskAssignmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TaskApprovalService {

    private final TaskAssignmentRepository repo;
    private final TaskAssignmentAuditRepository auditRepo;

    public TaskApprovalService(TaskAssignmentRepository repo,
                               TaskAssignmentAuditRepository auditRepo) {
        this.repo = repo;
        this.auditRepo = auditRepo;
    }

    public TaskAssignment approve(UUID assignmentId, String userId) {

        TaskAssignment ta = repo.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        ta.setStatus(ApprovalStatus.APPROVED);
        ta.setApprovedBy(userId);
        ta.setApprovedAt(LocalDateTime.now());

        repo.save(ta);

        if (ta.getExecutionMode() == ExecutionMode.HIERARCHICAL) {
            activateNextLevelIfEligible(ta);
        }

        return ta;
    }


    private void activateNextLevelIfEligible(TaskAssignment ta) {

        List<TaskAssignment> current =
                repo.findByEntityIdAndLevel(ta.getEntityId(), ta.getLevel());

        boolean allApproved = current.stream()
                .allMatch(t -> t.getStatus() == ApprovalStatus.APPROVED);

        if (!allApproved) return;

        List<TaskAssignment> next =
                repo.findByEntityIdAndLevel(ta.getEntityId(), ta.getLevel() + 1);

        next.forEach(t -> t.setActive(true));
        repo.saveAll(next);
    }

    private void logAudit(TaskAssignment ta,
                          ApprovalStatus oldStatus,
                          ApprovalStatus newStatus,
                          String user,
                          String comment) {

        TaskAssignmentAudit audit = new TaskAssignmentAudit(
                null,
                ta.getTaskAssignmentId(),
                oldStatus,
                newStatus,
                user,
                LocalDateTime.now(),
                comment
        );
        auditRepo.save(audit);
    }
}
