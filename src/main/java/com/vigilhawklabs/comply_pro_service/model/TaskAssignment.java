package com.vigilhawklabs.comply_pro_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "task_assignments",
        indexes = {
                @Index(name = "idx_task_assign_entity", columnList = "entity_id"),
                @Index(name = "idx_task_assign_tenant", columnList = "tenant_id")
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "approval_id", nullable = false, updatable = false)
    private UUID taskAssignmentId;

    @Column(name = "entity_id", nullable = false)
    private UUID entityId;

    @Enumerated(EnumType.STRING)
    @Column(name = "principal_type", nullable = false, length = 20)
    private PrincipalType principalType;

    @Column(name = "principal_id", nullable = false, length = 64)
    private String principalId;

    // approval hierarchy
    @Column(name = "level", nullable = false)
    private Integer level = 0;

    @Column(name = "sequence", nullable = false)
    private Integer sequence = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "execution_mode", nullable = false, length = 20)
    private ExecutionMode executionMode = ExecutionMode.ALL_AT_ONCE;

    // approval state
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ApprovalStatus status = ApprovalStatus.PENDING;

    @Column(name = "approved_by", length = 64)
    private String approvedBy;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "rejected_reason", length = 255)
    private String rejectedReason;

    @Column(name = "tenant_id", nullable = false, length = 64)
    private String tenantId;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;
}
