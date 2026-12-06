package com.sifeware.billsSplit.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.sifeware.billsSplit.dto.UserGetDTO;
import com.sifeware.billsSplit.model.User;


@Mapper(componentModel = "spring")
public interface UserMapper {
    UserGetDTO toUserGetDTO(User user);
    User toUser(UserGetDTO userGetDTO);
}
