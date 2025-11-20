package ru.vladislav.naujava;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.vladislav.naujava.entity.City;
import ru.vladislav.naujava.entity.GeneratedPerson;
import ru.vladislav.naujava.repository.CityRepository;
import ru.vladislav.naujava.repository.GeneratedPersonRepository;

import java.util.List;

@SpringBootTest
class CriteriaApiTest {

    private final GeneratedPersonRepository generatedPersonRepository;
    private final CityRepository cityRepository;

    @Autowired
    CriteriaApiTest(GeneratedPersonRepository generatedPersonRepository, CityRepository cityRepository) {
        this.generatedPersonRepository = generatedPersonRepository;
        this.cityRepository = cityRepository;
    }

    @Test
    void testFindByHouseNumberAndApartmentNumberCriteria() {
        GeneratedPerson person = new GeneratedPerson();
        person.setHouseNumber("15");
        person.setApartmentNumber("30");
        GeneratedPerson savedPerson = generatedPersonRepository.save(person);

        List<GeneratedPerson> foundPersons = generatedPersonRepository.findByHouseNumberAndApartmentNumber("15", "30");

        Assertions.assertNotNull(foundPersons);
        Assertions.assertFalse(foundPersons.isEmpty());
        Assertions.assertEquals(savedPerson.getId(), foundPersons.get(0).getId());
        Assertions.assertEquals("15", foundPersons.get(0).getHouseNumber());
        Assertions.assertEquals("30", foundPersons.get(0).getApartmentNumber());
    }
}