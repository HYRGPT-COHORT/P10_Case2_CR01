package com.deloitte.its.issue.dto;

import com.deloitte.its.issue.entity.IssuePriority;
import com.deloitte.its.issue.entity.IssueStatus;
import com.deloitte.its.issue.entity.IssueType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * DTO for Issue response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IssueResponseDTO {

    private Integer id;
    private String summary;
    private String description;
    private IssuePriority priority;
    private IssueStatus status;
    private IssueType type;
    private Integer project;
    private Integer assignee;
    private Integer createdBy;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
    private String sprint;
    private Integer storyPoint;
    private String tags;
}
