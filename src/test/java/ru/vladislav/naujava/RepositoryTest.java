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
class RepositoryTest {

    private final CityRepository cityRepository;
    private final GeneratedPersonRepository generatedPersonRepository;

    @Autowired
    RepositoryTest(CityRepository cityRepository, GeneratedPersonRepository generatedPersonRepository) {
        this.cityRepository = cityRepository;
        this.generatedPersonRepository = generatedPersonRepository;
    }

    @Test
    void testFindCityByNameAndCountry() {
        City city = new City();
        city.setName("TestCity");
        city.setCountry("TestCountry");
        city.setRegion("TestRegion");
        City savedCity = cityRepository.save(city);

        List<City> foundCities = cityRepository.findByNameAndCountry("TestCity", "TestCountry");

        Assertions.assertNotNull(foundCities);
        Assertions.assertFalse(foundCities.isEmpty());
        Assertions.assertEquals(savedCity.getId(), foundCities.get(0).getId());
        Assertions.assertEquals("TestCity", foundCities.get(0).getName());
        Assertions.assertEquals("TestCountry", foundCities.get(0).getCountry());
    }

    @Test
    void testFindByHouseNumberAndApartmentNumber() {
        GeneratedPerson person = new GeneratedPerson();
        person.setHouseNumber("10");
        person.setApartmentNumber("25");
        GeneratedPerson savedPerson = generatedPersonRepository.save(person);

        List<GeneratedPerson> foundPersons = generatedPersonRepository.findByHouseNumberAndApartmentNumber("10", "25");

        Assertions.assertNotNull(foundPersons);
        Assertions.assertFalse(foundPersons.isEmpty());
        Assertions.assertEquals(savedPerson.getId(), foundPersons.get(0).getId());
        Assertions.assertEquals("10", foundPersons.get(0).getHouseNumber());
        Assertions.assertEquals("25", foundPersons.get(0).getApartmentNumber());
    }
}