package org.example.modelmapper;


import org.example.dto.PersonCustomDTO;
import org.example.entity.Person;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;

public class MainModelMapperCustom {
    public static void main(String[] args) {
                Person person = new Person();
        person.setAge((byte) 1);
        person.setEmail("email");
        person.setGender('m');
        person.setName("name");
        person.setLastname("lastname");
        person.setId(1L);

        PersonCustomDTO personCustomDTO = new PersonCustomDTO();

        ModelMapper modelMapper = new ModelMapper();

        TypeMap<Person, PersonCustomDTO> propertyMapper = modelMapper.createTypeMap(Person.class, PersonCustomDTO.class);
        propertyMapper.addMapping(
                p -> p.getId(),
                (dest, value) -> dest.setIdDTO(value != null ? (long) value : 0));
        propertyMapper.addMapping(Person::getName, PersonCustomDTO::setNameDTO);
        propertyMapper.addMapping(Person::getLastname, PersonCustomDTO::setLastnameDTO);
        propertyMapper.addMapping(Person::getGender, PersonCustomDTO::setGenderDTO);
        propertyMapper.addMapping(Person::getAge, PersonCustomDTO::setAgeDTO);
        propertyMapper.addMapping(Person::getEmail, PersonCustomDTO::setEmailDTO);

        personCustomDTO = modelMapper.map(person, PersonCustomDTO.class);

        System.out.println(personCustomDTO);

    }
}