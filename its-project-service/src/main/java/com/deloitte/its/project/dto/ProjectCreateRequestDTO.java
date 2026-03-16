package com.deloitte.its.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectCreateRequestDTO {

    @NotBlank(message = "Project name is required")
    @Size(max = 25, message = "Project name cannot exceed 25 characters")
    private String projectName;

    @NotNull(message = "Project owner is required")
    private Integer projectOwner;

    private LocalDate startDate;

    private LocalDate endDate;
}
