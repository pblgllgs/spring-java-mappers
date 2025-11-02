package org.example.mapstructmapper;

import org.example.dto.PersonDefaultDTO;
import org.example.entity.Person;

public class MainMapstructDefault {
    public static void main(String[] args) {

        Person person = new Person();
        person.setAge((byte) 1);
        person.setEmail("email");
        person.setGender('m');
        person.setName("name");
        person.setLastname("lastname");
        person.setId(1L);

        System.out.println(person);

        PersonDefaultDTO mapped = PersonMapper.INSTANCE.personToPersonDefaultDTO(person);

        System.out.println(mapped);

    }
}
