package com.vigilhawklabs.comply_pro_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "task_assignment_audit")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskAssignmentAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private UUID taskAssignmentId;

    @Enumerated(EnumType.STRING)
    private ApprovalStatus oldStatus;

    @Enumerated(EnumType.STRING)
    private ApprovalStatus newStatus;

    private String actionBy;

    private LocalDateTime actionAt;

    private String comment;
}
