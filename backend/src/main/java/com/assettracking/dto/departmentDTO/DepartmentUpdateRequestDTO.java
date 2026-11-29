package com.assettracking.dto.departmentDTO;

import com.assettracking.entity.type.Status;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartmentUpdateRequestDTO {
    private String departmentName;

    private String description;

    private Status status;
}
