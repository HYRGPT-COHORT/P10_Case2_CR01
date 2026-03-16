package com.deloitte.its.issue.dto;

import com.deloitte.its.issue.entity.IssuePriority;
import com.deloitte.its.issue.entity.IssueStatus;
import com.deloitte.its.issue.entity.IssueType;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for updating an existing Issue
 * All fields are optional - only provided fields will be updated
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IssueUpdateRequestDTO {

    @Size(max = 255, message = "Summary must not exceed 255 characters")
    private String summary;

    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;

    private IssuePriority priority;

    private IssueStatus status;

    private IssueType type;

    @Positive(message = "Project ID must be positive")
    private Integer project;

    private Integer assignee;

    private String sprint;

    @Positive(message = "Story point must be positive")
    private Integer storyPoint;

    private String tags;
}
