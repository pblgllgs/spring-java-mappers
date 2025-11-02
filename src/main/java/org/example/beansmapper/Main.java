package org.example.beansmapper;


import org.apache.commons.beanutils.BeanUtils;
import org.example.dto.PersonDefaultDTO;
import org.example.entity.Person;

import java.lang.reflect.InvocationTargetException;

public class Main {
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {

        Person person = new Person();
        person.setAge((byte) 1);
        person.setEmail("email");
        person.setGender('m');
        person.setName("name");
        person.setLastname("lastname");
        person.setId(1L);

        System.out.println(person);

        PersonDefaultDTO personDefaultDTO = new PersonDefaultDTO();

        BeanUtils.copyProperties(personDefaultDTO, person);

        System.out.println(personDefaultDTO);

    }
}