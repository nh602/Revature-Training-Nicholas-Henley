package com.cts.mapper;

import org.mapstruct.Mapper;

import com.cts.dto.UserDTO;
import com.cts.model.User;

@Mapper 
public interface UserMapper {
    UserDTO toDTO(User user);
    User toEntity(UserDTO udto);
}
