package com.deloitte.its.project.service;

import com.deloitte.its.project.dto.ProjectCreateRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.dto.ProjectUpdateRequestDTO;

import java.util.List;

public interface ProjectService {

    ProjectResponseDTO createProject(ProjectCreateRequestDTO projectRequest);

    ProjectResponseDTO getProjectById(Integer projectId);

    List<ProjectResponseDTO> getAllProjects();

    List<ProjectResponseDTO> getProjectsByOwnerId(Integer ownerId);

    ProjectResponseDTO updateProject(Integer projectId, ProjectUpdateRequestDTO projectUpdate);

    void deleteProject(Integer projectId);

    ProjectResponseDTO getProjectByName(String projectName);
}
