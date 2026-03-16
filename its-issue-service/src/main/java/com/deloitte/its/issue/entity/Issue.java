package com.deloitte.its.issue.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * Issue Entity - Represents an issue in the Issue Tracking System
 */
@Entity
@Table(name = "issues")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String summary;

    @Column(length = 255)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssuePriority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;

    @Column(nullable = false)
    private Integer project;  // Foreign key to Project Service

    private Integer assignee;  // Foreign key to User Service (nullable)

    @Column(name = "created_by", nullable = false)
    private Integer createdBy;  // Foreign key to User Service

    @Column(name = "created_on", nullable = false, updatable = false)
    private LocalDate createdOn;

    @Column(name = "last_updated")
    private LocalDate lastUpdated;

    private String sprint;

    @Column(name = "story_point")
    private Integer storyPoint;

    private String tags;

    /**
     * Lifecycle callback - Sets creation and update timestamps
     */
    @PrePersist
    protected void onCreate() {
        createdOn = LocalDate.now();
        lastUpdated = LocalDate.now();
    }

    /**
     * Lifecycle callback - Updates the last updated timestamp
     */
    @PreUpdate
    protected void onUpdate() {
        lastUpdated = LocalDate.now();
    }
}
