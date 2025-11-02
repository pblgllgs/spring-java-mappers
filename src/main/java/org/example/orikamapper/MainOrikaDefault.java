package org.example.orikamapper;

import ma.glasnost.orika.MapperFacade;
import ma.glasnost.orika.MapperFactory;
import ma.glasnost.orika.impl.DefaultMapperFactory;
import org.example.entity.Person;
import org.example.dto.PersonDefaultDTO;

public class MainOrikaDefault {
    public static void main(String[] args) {
        MapperFactory mapperFactory = new DefaultMapperFactory.Builder().build();
        mapperFactory.classMap(Person.class, PersonDefaultDTO.class);

        MapperFacade mapperFacade = mapperFactory.getMapperFacade();

        Person person = new Person();
        person.setAge((byte) 1);
        person.setEmail("email");
        person.setGender('m');
        person.setName("name");
        person.setLastname("lastname");
        person.setId(1L);

        System.out.println(person);

        PersonDefaultDTO defaultDTO = mapperFacade.map(person, PersonDefaultDTO.class);

        System.out.println(defaultDTO);
    }
}
