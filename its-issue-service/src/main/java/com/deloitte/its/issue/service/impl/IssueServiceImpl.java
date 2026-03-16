package com.deloitte.its.issue.service.impl;

import com.deloitte.its.issue.dto.IssueCreateRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.dto.IssueUpdateRequestDTO;
import com.deloitte.its.issue.entity.Issue;
import com.deloitte.its.issue.exception.IssueNotFoundException;
import com.deloitte.its.issue.repo.IssueRepo;
import com.deloitte.its.issue.service.IssueService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of IssueService
 * Uses ModelMapper for Entity-DTO conversions
 */
@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepo issueRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public IssueResponseDTO createIssue(IssueCreateRequestDTO requestDTO) {
        // Map DTO to Entity using ModelMapper
        Issue issue = modelMapper.map(requestDTO, Issue.class);
        
        // Save entity
        Issue savedIssue = issueRepo.save(issue);
        
        // Map Entity to Response DTO using ModelMapper
        return modelMapper.map(savedIssue, IssueResponseDTO.class);
    }

    @Override
    public IssueResponseDTO getIssueById(Integer id) {
        Issue issue = issueRepo.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));
        
        // Map Entity to Response DTO using ModelMapper
        return modelMapper.map(issue, IssueResponseDTO.class);
    }

    @Override
    public IssueResponseDTO updateIssue(Integer id, IssueUpdateRequestDTO requestDTO) {
        Issue issue = issueRepo.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));

        // Update only non-null fields using ModelMapper
        // Skip null values is enabled in ModelMapperConfig
        modelMapper.map(requestDTO, issue);
        
        // Save updated entity
        Issue updatedIssue = issueRepo.save(issue);
        
        // Map Entity to Response DTO using ModelMapper
        return modelMapper.map(updatedIssue, IssueResponseDTO.class);
    }

    @Override
    public List<IssueResponseDTO> getAllIssues() {
        List<Issue> issues = issueRepo.findAll();
        
        // Map List of Entities to List of Response DTOs using ModelMapper
        return issues.stream()
                .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<IssueResponseDTO> getIssuesByProjectId(Integer projectId) {
        List<Issue> issues = issueRepo.findByProject(projectId);
        
        // Map List of Entities to List of Response DTOs using ModelMapper
        return issues.stream()
                .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<IssueResponseDTO> getIssuesByOwnerId(Integer ownerId) {
        List<Issue> issues = issueRepo.findByCreatedBy(ownerId);
        
        // Map List of Entities to List of Response DTOs using ModelMapper
        return issues.stream()
                .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<IssueResponseDTO> getIssuesByAssigneeId(Integer assigneeId) {
        List<Issue> issues = issueRepo.findByAssignee(assigneeId);
        
        // Map List of Entities to List of Response DTOs using ModelMapper
        return issues.stream()
                .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
                .collect(Collectors.toList());
    }
}
