package org.example.modelmapper;

import org.example.dto.PersonDefaultDTO;
import org.example.entity.Person;
import org.modelmapper.ModelMapper;

public class MainModelMapperDefault {
    public static void main(String[] args) {

        Person person = new Person();
        person.setAge((byte) 1);
        person.setEmail("email");
        person.setGender('m');
        person.setName("name");
        person.setLastname("lastname");
        person.setId(1L);

        System.out.println(person);

        ModelMapper modelMapper = new ModelMapper();

        PersonDefaultDTO mapped = modelMapper.map(person, PersonDefaultDTO.class);

        System.out.println(mapped);


    }
}