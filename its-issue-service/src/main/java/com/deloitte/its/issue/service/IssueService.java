package com.deloitte.its.issue.service;

import com.deloitte.its.issue.dto.IssueCreateRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.dto.IssueUpdateRequestDTO;
import java.util.List;

/**
 * Service interface for Issue operations
 */
public interface IssueService {

    /**
     * Create a new issue
     * 
     * @param requestDTO Issue creation request
     * @return Created issue response
     */
    IssueResponseDTO createIssue(IssueCreateRequestDTO requestDTO);

    /**
     * Get issue by ID
     * 
     * @param id Issue ID
     * @return Issue response
     */
    IssueResponseDTO getIssueById(Integer id);

    /**
     * Update issue by ID
     * 
     * @param id Issue ID
     * @param requestDTO Issue update request
     * @return Updated issue response
     */
    IssueResponseDTO updateIssue(Integer id, IssueUpdateRequestDTO requestDTO);

    /**
     * Get all issues
     * 
     * @return List of all issues
     */
    List<IssueResponseDTO> getAllIssues();

    /**
     * Get issues by project ID
     * 
     * @param projectId Project ID
     * @return List of issues in the project
     */
    List<IssueResponseDTO> getIssuesByProjectId(Integer projectId);

    /**
     * Get issues by owner ID (created by)
     * 
     * @param ownerId Owner user ID
     * @return List of issues created by the owner
     */
    List<IssueResponseDTO> getIssuesByOwnerId(Integer ownerId);

    /**
     * Get issues by assignee ID
     * 
     * @param assigneeId Assignee user ID
     * @return List of issues assigned to the user
     */
    List<IssueResponseDTO> getIssuesByAssigneeId(Integer assigneeId);
}
