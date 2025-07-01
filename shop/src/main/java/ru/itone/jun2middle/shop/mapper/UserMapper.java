package ru.itone.jun2middle.shop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import ru.itone.jun2middle.shop.model.dto.UserDto;
import ru.itone.jun2middle.shop.model.entity.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserDto toDto(User entity);

    @Mapping(target = "id", ignore = true)
    User toEntity(UserDto dto);

}
