package com.deloitte.its.project.controller;

import com.deloitte.its.project.dto.ProjectCreateRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.dto.ProjectUpdateRequestDTO;
import com.deloitte.its.project.feign.IssueServiceClient;
import com.deloitte.its.project.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;
    private final IssueServiceClient issueServiceClient;

    // POST /api/projects - Create a new project
    @PostMapping
    public ResponseEntity<?> createProject(@Valid @RequestBody ProjectCreateRequestDTO projectRequest) {
        ProjectResponseDTO response = projectService.createProject(projectRequest);
        
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("message", "Project created successfully");
        responseBody.put("project", response);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
    }

    // GET /api/projects/{projectId} - Get project by ID
    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> getProjectById(@PathVariable Integer projectId) {
        ProjectResponseDTO response = projectService.getProjectById(projectId);
        return ResponseEntity.ok(response);
    }

    // GET /api/projects - Get all projects
    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() {
        List<ProjectResponseDTO> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }

    // GET /api/projects/owner/{ownerId} - Get projects by owner ID
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByOwnerId(@PathVariable Integer ownerId) {
        List<ProjectResponseDTO> projects = projectService.getProjectsByOwnerId(ownerId);
        return ResponseEntity.ok(projects);
    }

    // PUT /api/projects/{projectId} - Update project
    @PutMapping("/{projectId}")
    public ResponseEntity<?> updateProject(
            @PathVariable Integer projectId,
            @Valid @RequestBody ProjectUpdateRequestDTO projectUpdate) {
        
        ProjectResponseDTO response = projectService.updateProject(projectId, projectUpdate);
        
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("message", "Project updated successfully");
        responseBody.put("project", response);
        
        return ResponseEntity.ok(responseBody);
    }

    // DELETE /api/projects/{projectId} - Delete project
    @DeleteMapping("/{projectId}")
    public ResponseEntity<?> deleteProject(@PathVariable Integer projectId) {
        projectService.deleteProject(projectId);
        
        Map<String, String> responseBody = new HashMap<>();
        responseBody.put("message", "Project deleted successfully");
        
        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/{projectId}/issues")
    public ResponseEntity<?> getProjectIssues(@PathVariable Integer projectId) {
        projectService.getProjectById(projectId);
        return ResponseEntity.ok(issueServiceClient.getIssuesByProjectId(projectId));
    }

    @GetMapping("/projectName/{projectName}/issues")
    public ResponseEntity<?> getProjectIssuesByName(@PathVariable String projectName) {
        ProjectResponseDTO project = projectService.getProjectByName(projectName);
        return ResponseEntity.ok(issueServiceClient.getIssuesByProjectId(project.getId()));
    }
}

