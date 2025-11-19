package ru.vladislav.naujava.service;

import ru.vladislav.naujava.entity.Person;

public interface PersonService {
    void createPerson(Long id, String name, String phone, String address);
    Person findById(Long id);
    void deleteById(Long id);
    void updatePhone(Long id, String newPhone);
    void updateAddress(Long id, String newAddress);
}
