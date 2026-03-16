package com.deloitte.its.project.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.deloitte.its.project.client.UserServiceRestClient;
import com.deloitte.its.project.dto.ProjectCreateRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.dto.ProjectUpdateRequestDTO;
import com.deloitte.its.project.entity.Project;
import com.deloitte.its.project.exception.InvalidProjectDateException;
import com.deloitte.its.project.exception.ProjectAlreadyExistsException;
import com.deloitte.its.project.exception.ProjectNotFoundException;
import com.deloitte.its.project.exception.UnauthorizedActionException;
import com.deloitte.its.project.repo.ProjectRepo;
import com.deloitte.its.project.service.ProjectService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepo projectRepo;
    private final UserServiceRestClient userServiceRestClient;

    @Override
    public ProjectResponseDTO createProject(ProjectCreateRequestDTO projectRequest) {
        Map<String, Object> user = userServiceRestClient.getUserById(projectRequest.getProjectOwner());

        // Only PROJECTOWNER role is allowed to create a project
        String role = user != null ? String.valueOf(user.get("role")) : null;
        if (!"PROJECTOWNER".equals(role)) {
            throw new UnauthorizedActionException(
                "Only users with role PROJECTOWNER can create a project");
        }

        // Check if project name already exists
        if (projectRepo.existsByProjectName(projectRequest.getProjectName())) {
            throw new ProjectAlreadyExistsException(
                "Project with name '" + projectRequest.getProjectName() + "' already exists");
        }

        // Validate dates if both are provided
        if (projectRequest.getStartDate() != null && projectRequest.getEndDate() != null) {
            if (projectRequest.getEndDate().isBefore(projectRequest.getStartDate())) {
                throw new InvalidProjectDateException(
                    "End date cannot be before start date");
            }
        }

        // Create new project
        Project project = Project.builder()
                .projectName(projectRequest.getProjectName())
                .projectOwner(projectRequest.getProjectOwner())
                .startDate(projectRequest.getStartDate())
                .endDate(projectRequest.getEndDate())
                .build();

        Project savedProject = projectRepo.save(project);

        return mapToResponseDTO(savedProject);
    }

    @Override
    public ProjectResponseDTO getProjectById(Integer projectId) {
        Project project = projectRepo.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                    "Project not found with ID: " + projectId));

        return mapToResponseDTO(project);
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        List<Project> projects = projectRepo.findAll();

        return projects.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByOwnerId(Integer ownerId) {
        userServiceRestClient.getUserById(ownerId);
        List<Project> projects = projectRepo.findByProjectOwner(ownerId);

        return projects.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponseDTO updateProject(Integer projectId, ProjectUpdateRequestDTO projectUpdate) {
        Project project = projectRepo.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException(
                    "Project not found with ID: " + projectId));

        // Update fields if provided
        if (projectUpdate.getProjectName() != null) {
            project.setProjectName(projectUpdate.getProjectName());
        }
        if (projectUpdate.getStartDate() != null) {
            project.setStartDate(projectUpdate.getStartDate());
        }
        if (projectUpdate.getEndDate() != null) {
            project.setEndDate(projectUpdate.getEndDate());
        }

        // Validate dates after update
        if (project.getStartDate() != null && project.getEndDate() != null) {
            if (project.getEndDate().isBefore(project.getStartDate())) {
                throw new InvalidProjectDateException(
                    "End date cannot be before start date");
            }
        }

        Project updatedProject = projectRepo.save(project);

        return mapToResponseDTO(updatedProject);
    }

    @Override
    public void deleteProject(Integer projectId) {
        if (!projectRepo.existsById(projectId)) {
            throw new ProjectNotFoundException(
                "Project not found with ID: " + projectId);
        }

        projectRepo.deleteById(projectId);
    }

    @Override
    public ProjectResponseDTO getProjectByName(String projectName) {
        Project project = projectRepo.findByProjectName(projectName)
                .orElseThrow(() -> new ProjectNotFoundException(
                    "Project not found with name: " + projectName));

        return mapToResponseDTO(project);
    }

    // Helper method to map Entity to DTO
    private ProjectResponseDTO mapToResponseDTO(Project project) {
        return new ProjectResponseDTO(
                project.getId(),
                project.getProjectName(),
                project.getProjectOwner(),
                project.getStartDate(),
                project.getEndDate()
        );
    }
}
