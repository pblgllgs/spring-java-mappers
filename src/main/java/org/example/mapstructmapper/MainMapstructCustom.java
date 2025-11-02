package org.example.mapstructmapper;

import org.example.dto.PersonCustomDTO;
import org.example.dto.PersonDefaultDTO;
import org.example.entity.Person;

public class MainMapstructCustom {
    public static void main(String[] args) {

        Person person = new Person();
        person.setAge((byte) 1);
        person.setEmail("email");
        person.setGender('m');
        person.setName("name");
        person.setLastname("lastname");
        person.setId(1L);

        System.out.println(person);

        PersonCustomDTO mapped = PersonMapper.INSTANCE.personToPersonCustomDTO(person);

        System.out.println(mapped);

    }
}
