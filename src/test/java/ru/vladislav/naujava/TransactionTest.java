package ru.vladislav.naujava;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.vladislav.naujava.entity.FirstName;
import ru.vladislav.naujava.entity.Gender;
import ru.vladislav.naujava.entity.GeneratedPerson;
import ru.vladislav.naujava.repository.FirstNameRepository;
import ru.vladislav.naujava.repository.GenderRepository;
import ru.vladislav.naujava.repository.GeneratedPersonRepository;
import ru.vladislav.naujava.service.PersonTransactionService;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class TransactionTest {

    private final PersonTransactionService personTransactionService;
    private final FirstNameRepository firstNameRepository;
    private final GeneratedPersonRepository generatedPersonRepository;
    private final GenderRepository genderRepository;

    @Autowired
    TransactionTest(PersonTransactionService personTransactionService,
                    FirstNameRepository firstNameRepository,
                    GeneratedPersonRepository generatedPersonRepository,
                    GenderRepository genderRepository) {
        this.personTransactionService = personTransactionService;
        this.firstNameRepository = firstNameRepository;
        this.generatedPersonRepository = generatedPersonRepository;
        this.genderRepository = genderRepository;
    }

    @Test
    void testDeleteFirstNameWithPersonsSuccess() {
        Gender gender = new Gender();
        gender.setCode("M");
        gender.setName("Male");
        Gender savedGender = genderRepository.save(gender);

        FirstName firstName = new FirstName();
        firstName.setName("TestFirstName");
        firstName.setGender(savedGender);
        FirstName savedFirstName = firstNameRepository.save(firstName);

        GeneratedPerson person1 = new GeneratedPerson();
        person1.setFirstName(savedFirstName);
        person1.setHouseNumber("1");
        generatedPersonRepository.save(person1);

        GeneratedPerson person2 = new GeneratedPerson();
        person2.setFirstName(savedFirstName);
        person2.setHouseNumber("2");
        generatedPersonRepository.save(person2);

        personTransactionService.deleteFirstNameWithPersons(savedFirstName.getId());

        Optional<FirstName> foundFirstName = firstNameRepository.findById(savedFirstName.getId());
        Assertions.assertTrue(foundFirstName.isEmpty());

        List<GeneratedPerson> foundPersons = generatedPersonRepository.findByFirstNameId(savedFirstName.getId());
        Assertions.assertTrue(foundPersons.isEmpty());
    }

    @Test
    void testDeleteFirstNameWithPersonsRollback() {
        Gender gender = new Gender();
        gender.setCode("F");
        gender.setName("Female");
        Gender savedGender = genderRepository.save(gender);

        FirstName firstName = new FirstName();
        firstName.setName("RollbackTestName");
        firstName.setGender(savedGender);
        FirstName savedFirstName = firstNameRepository.save(firstName);

        GeneratedPerson person = new GeneratedPerson();
        person.setFirstName(savedFirstName);
        person.setHouseNumber("100");
        GeneratedPerson savedPerson = generatedPersonRepository.save(person);

        try {
            personTransactionService.deleteFirstNameWithPersons(999999L);
        } catch (Exception e) {
        }

        Optional<FirstName> foundFirstName = firstNameRepository.findById(savedFirstName.getId());
        Assertions.assertTrue(foundFirstName.isPresent());

        Optional<GeneratedPerson> foundPerson = generatedPersonRepository.findById(savedPerson.getId());
        Assertions.assertTrue(foundPerson.isPresent());
    }
}