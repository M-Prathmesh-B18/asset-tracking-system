package com.assettracking.dto.LocationDTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LocationRequestDTO {
    @NotBlank(message = "location name must be required")
    private String locationName;

    @NotBlank(message = "location code must be required")
    private String locationCode;
}
