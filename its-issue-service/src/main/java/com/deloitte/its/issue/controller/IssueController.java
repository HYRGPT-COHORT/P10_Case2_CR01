package com.deloitte.its.issue.controller;

import com.deloitte.its.issue.dto.IssueCreateRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.dto.IssueUpdateRequestDTO;
import com.deloitte.its.issue.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Issue operations
 * Base URL: /api/issues
 */
@RestController
@RequestMapping("/api/issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    /**
     * Create a new issue
     * POST /api/issues
     */
    @PostMapping
    public ResponseEntity<IssueResponseDTO> createIssue(@Valid @RequestBody IssueCreateRequestDTO requestDTO) {
        IssueResponseDTO response = issueService.createIssue(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get issue by ID
     * GET /api/issues/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<IssueResponseDTO> getIssueById(@PathVariable Integer id) {
        IssueResponseDTO response = issueService.getIssueById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Update issue by ID
     * PUT /api/issues/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<IssueResponseDTO> updateIssue(
            @PathVariable Integer id,
            @Valid @RequestBody IssueUpdateRequestDTO requestDTO) {
        IssueResponseDTO response = issueService.updateIssue(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    /**
     * Get all issues
     * GET /api/issues
     */
    @GetMapping
    public ResponseEntity<List<IssueResponseDTO>> getAllIssues() {
        List<IssueResponseDTO> response = issueService.getAllIssues();
        return ResponseEntity.ok(response);
    }

    /**
     * Get issues by project ID
     * GET /api/issues/project/{projectId}
     */
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectId(@PathVariable Integer projectId) {
        List<IssueResponseDTO> response = issueService.getIssuesByProjectId(projectId);
        return ResponseEntity.ok(response);
    }

    /**
     * Get issues by owner ID (created by)
     * GET /api/issues/owner/{ownerId}
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByOwnerId(@PathVariable Integer ownerId) {
        List<IssueResponseDTO> response = issueService.getIssuesByOwnerId(ownerId);
        return ResponseEntity.ok(response);
    }

    /**
     * Get issues by assignee ID
     * GET /api/issues/assignee/{assigneeId}
     */
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByAssigneeId(@PathVariable Integer assigneeId) {
        List<IssueResponseDTO> response = issueService.getIssuesByAssigneeId(assigneeId);
        return ResponseEntity.ok(response);
    }
}
