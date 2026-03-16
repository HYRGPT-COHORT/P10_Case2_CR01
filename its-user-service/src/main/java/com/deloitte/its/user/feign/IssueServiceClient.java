package com.deloitte.its.user.feign;
 
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
 
import java.util.List;
 
/**
* Feign Client to communicate with Issue Service
* This will be used to fetch issues assigned to a user for dashboard
*/
@FeignClient(name = "ISSUE-SERVICE", url = "${issue.service.url:http://localhost:8083}")
public interface IssueServiceClient {
 
    /**
     * Get all issues assigned to a specific user
     * @param assigneeId User ID
     * @return List of issues
     */
    @GetMapping("/api/issues/assignee/{assigneeId}")
    List<Object> getIssuesByAssignee(@PathVariable("assigneeId") Integer assigneeId);
 
    /**
     * Get issue count for a user
     * @param assigneeId User ID
     * @return Count of issues
     */
//    @GetMapping("/api/issues/assignee/{assigneeId}/count")
//    Long getIssueCountByAssignee(@PathVariable("assigneeId") Integer assigneeId);
}