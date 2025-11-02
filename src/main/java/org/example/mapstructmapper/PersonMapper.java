package org.example.mapstructmapper;

import org.example.dto.PersonCustomDTO;
import org.example.dto.PersonDefaultDTO;
import org.example.entity.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PersonMapper {

    PersonMapper INSTANCE = Mappers.getMapper(PersonMapper.class);

    PersonDefaultDTO personToPersonDefaultDTO(Person person);

    @Mapping(source = "id",target = "idDTO")
    @Mapping(source = "name",target = "nameDTO")
    @Mapping(source = "lastname",target = "lastnameDTO")
    @Mapping(source = "age",target = "ageDTO")
    @Mapping(source = "email",target = "emailDTO")
    @Mapping(source = "gender",target = "genderDTO")
    PersonCustomDTO personToPersonCustomDTO(Person person);
}
