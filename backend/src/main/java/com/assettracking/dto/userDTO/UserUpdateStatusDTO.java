package com.assettracking.dto.userDTO;

import com.assettracking.entity.type.UserStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateStatusDTO {
    @NotNull(message="Status id required")
    private UserStatus status;
}
