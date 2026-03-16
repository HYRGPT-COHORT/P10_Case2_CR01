package com.deloitte.its.project.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@FeignClient(name = "ISSUE-SERVICE", url = "${issue.service.url:http://localhost:8083}")
public interface IssueServiceClient {

	@GetMapping("/api/issues/project/{projectId}")
	List<Map<String, Object>> getIssuesByProjectId(@PathVariable("projectId") Integer projectId);
}
