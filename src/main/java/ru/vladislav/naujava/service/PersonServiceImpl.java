package ru.vladislav.naujava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vladislav.naujava.entity.Person;
import ru.vladislav.naujava.repository.PersonRepository;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public void createPerson(Long id, String name, String phone, String address) {
        Person newPerson = new Person();
        newPerson.setId(id);
        newPerson.setName(name);
        newPerson.setPhone(phone);
        newPerson.setAddress(address);

        personRepository.create(newPerson);
    }

    @Override
    public Person findById(Long id) {
        return personRepository.read(id);
    }

    @Override
    public void deleteById(Long id) {
        personRepository.delete(id);
    }

    @Override
    public void updatePhone(Long id, String newPhone) {
        Person person = personRepository.read(id);
        person.setAddress(newPhone);
        personRepository.update(person);
    }

    @Override
    public void updateAddress(Long id, String newAddress) {
        Person person = personRepository.read(id);
        person.setAddress(newAddress);
        personRepository.update(person);
    }
}
