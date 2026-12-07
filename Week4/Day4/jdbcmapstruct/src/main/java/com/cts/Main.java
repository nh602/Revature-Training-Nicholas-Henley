package com.cts;


import org.mapstruct.factory.Mappers;

import com.cts.dto.UserDTO;
import com.cts.mapper.UserMapper;
import com.cts.model.*;

public class Main {
    public static void main(String[] args) {
        User user = new User(1, "Malcolm", "LastName", "123@numbers.edu");
        UserMapper mapper = Mappers.getMapper(UserMapper.class);

        UserDTO udto = mapper.toDTO(user);
        System.out.println(udto.toString());

        User remapped = mapper.toEntity(udto);
        System.out.println(remapped);

    }
}