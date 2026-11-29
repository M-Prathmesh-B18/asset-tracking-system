package com.assettracking.service;

import com.assettracking.dto.userDTO.UserRequestDTO;
import com.assettracking.dto.userDTO.UserResponseDTO;
import com.assettracking.dto.userDTO.UserUpdateRequestDTO;
import com.assettracking.dto.userDTO.UserUpdateStatusDTO;
import com.assettracking.entity.type.UserStatus;
import jakarta.validation.Valid;

import java.util.List;


public interface UserService {

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    public List<UserResponseDTO> getUsers();
    public UserResponseDTO getUserById(Long id);

    public  UserResponseDTO updateUser(@Valid Long id, UserUpdateRequestDTO req);

    public UserResponseDTO assignRoleToUser(Long id,String role);

    public UserResponseDTO changeUserStatus(Long id, UserUpdateStatusDTO status);
}
