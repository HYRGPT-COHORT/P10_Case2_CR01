package com.deloitte.its.project.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectUpdateRequestDTO {

    @Size(max = 25, message = "Project name cannot exceed 25 characters")
    private String projectName;

    private LocalDate startDate;

    private LocalDate endDate;
}
