package com.deloitte.its.issue.dto;

import com.deloitte.its.issue.entity.IssuePriority;
import com.deloitte.its.issue.entity.IssueStatus;
import com.deloitte.its.issue.entity.IssueType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for creating a new Issue
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IssueCreateRequestDTO {

    @NotBlank(message = "Summary is required")
    @Size(max = 255, message = "Summary must not exceed 255 characters")
    private String summary;

    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;

    @NotNull(message = "Priority is required")
    private IssuePriority priority;

    @NotNull(message = "Status is required")
    private IssueStatus status;

    @NotNull(message = "Type is required")
    private IssueType type;

    @NotNull(message = "Project ID is required")
    @Positive(message = "Project ID must be positive")
    private Integer project;

    private Integer assignee;  // Optional

    @NotNull(message = "Created By is required")
    @Positive(message = "Created By must be positive")
    private Integer createdBy;

    private String sprint;

    @Positive(message = "Story point must be positive")
    private Integer storyPoint;

    private String tags;
}
