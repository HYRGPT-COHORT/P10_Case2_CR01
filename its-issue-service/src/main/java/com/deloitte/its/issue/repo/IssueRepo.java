package com.deloitte.its.issue.repo;

import com.deloitte.its.issue.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository interface for Issue entity
 * Provides CRUD operations and custom query methods
 */
@Repository
public interface IssueRepo extends JpaRepository<Issue, Integer> {

    /**
     * Find all issues by project ID
     * 
     * @param projectId Project ID
     * @return List of issues in the project
     */
    List<Issue> findByProject(Integer projectId);

    /**
     * Find all issues by owner (created by)
     * 
     * @param ownerId Owner/Creator user ID
     * @return List of issues created by the owner
     */
    List<Issue> findByCreatedBy(Integer ownerId);

    /**
     * Find all issues by assignee
     * 
     * @param assigneeId Assignee user ID
     * @return List of issues assigned to the user
     */
    List<Issue> findByAssignee(Integer assigneeId);
}
