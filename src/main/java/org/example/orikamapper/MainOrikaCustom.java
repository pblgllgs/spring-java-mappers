package org.example.orikamapper;

import ma.glasnost.orika.MapperFacade;
import ma.glasnost.orika.MapperFactory;
import ma.glasnost.orika.impl.DefaultMapperFactory;
import org.example.dto.PersonCustomDTO;
import org.example.entity.Person;

public class MainOrikaCustom {
    public static void main(String[] args) {
        MapperFactory mapperFactory = new DefaultMapperFactory.Builder().build();
        mapperFactory.classMap(Person.class, PersonCustomDTO.class)
                .field("id","idDTO")
                .field("name","nameDTO")
                .field("lastname","lastnameDTO")
                .field("email","emailDTO")
                .field("age","ageDTO")
                .field("gender","genderDTO")
                .byDefault()
                .register();

        MapperFacade mapperFacade = mapperFactory.getMapperFacade();

        Person person = new Person();
        person.setAge((byte) 1);
        person.setEmail("email");
        person.setGender('m');
        person.setName("name");
        person.setLastname("lastname");
        person.setId(1L);

        System.out.println(person);

        PersonCustomDTO customDTO = mapperFacade.map(person, PersonCustomDTO.class);

        System.out.println(customDTO);
    }
}
