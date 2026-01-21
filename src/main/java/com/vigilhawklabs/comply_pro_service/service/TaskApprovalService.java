package com.vigilhawklabs.comply_pro_service.service;

import com.vigilhawklabs.comply_pro_service.model.*;
import com.vigilhawklabs.comply_pro_service.repository.TaskAssignmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.vigilhawklabs.comply_pro_service.exception.ApprovalException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TaskApprovalService {

    private final TaskAssignmentRepository repository;

    public TaskApprovalService(TaskAssignmentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public TaskAssignment approve(UUID assignmentId, String userId) {

        TaskAssignment ta = repository.findById(assignmentId)
                .orElseThrow(() ->
                        new RuntimeException("TaskAssignment not found"));

        // 🚫 block level jumping
        validatePreviousLevelsCompleted(ta);

        if (ta.getStatus() != ApprovalStatus.PENDING) {
            throw new IllegalStateException("Task already processed");
        }

        ta.setStatus(ApprovalStatus.APPROVED);
        ta.setApprovedBy(userId);
        ta.setApprovedAt(LocalDateTime.now());

        repository.save(ta);

        if (ta.getExecutionMode() == ExecutionMode.HIERARCHICAL) {
            activateNextLevelIfEligible(ta);
        }

        return ta;
    }

    /* ---------- VALIDATION ---------- */

    private void validatePreviousLevelsCompleted(TaskAssignment current) {

        List<TaskAssignment> allAssignments =
                repository.findByEntityId(current.getEntityId());

        boolean previousLevelsIncomplete = allAssignments.stream()
                .filter(a -> a.getLevel() < current.getLevel())
                .anyMatch(a -> a.getStatus() != ApprovalStatus.APPROVED);

        if (previousLevelsIncomplete) {
            throw new ApprovalException(
                    "Cannot approve level " + current.getLevel()
                            + ". Complete all previous levels first."
            );

        }
    }

    /* ---------- ACTIVATE NEXT LEVEL ---------- */

    private void activateNextLevelIfEligible(TaskAssignment approved) {

        List<TaskAssignment> allAssignments =
                repository.findByEntityId(approved.getEntityId());

        int currentLevel = approved.getLevel();

        boolean currentLevelComplete = allAssignments.stream()
                .filter(a -> a.getLevel() == currentLevel)
                .allMatch(a -> a.getStatus() == ApprovalStatus.APPROVED);

        if (!currentLevelComplete) {
            return;
        }

        allAssignments.stream()
                .filter(a -> a.getLevel() == currentLevel + 1)
                .forEach(a -> {
                    if (!a.isActive()) {
                        a.setActive(true);
                        repository.save(a);
                    }
                });
    }
}
