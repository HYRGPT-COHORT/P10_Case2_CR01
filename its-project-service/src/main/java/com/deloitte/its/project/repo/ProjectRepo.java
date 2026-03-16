package com.deloitte.its.project.repo;

import com.deloitte.its.project.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepo extends JpaRepository<Project, Integer> {
    
    List<Project> findByProjectOwner(Integer projectOwner);
    
    Optional<Project> findByProjectName(String projectName);
    
    boolean existsByProjectName(String projectName);
}
