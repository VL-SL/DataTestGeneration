package ru.vladislav.naujava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vladislav.naujava.entity.FirstName;
import ru.vladislav.naujava.entity.GeneratedPerson;
import ru.vladislav.naujava.repository.FirstNameRepository;
import ru.vladislav.naujava.repository.GeneratedPersonRepository;

import java.util.List;

@Service
public class PersonTransactionServiceImpl implements PersonTransactionService {

    private final FirstNameRepository firstNameRepository;
    private final GeneratedPersonRepository generatedPersonRepository;

    @Autowired
    public PersonTransactionServiceImpl(FirstNameRepository firstNameRepository,
                                        GeneratedPersonRepository generatedPersonRepository) {
        this.firstNameRepository = firstNameRepository;
        this.generatedPersonRepository = generatedPersonRepository;
    }

    @Override
    @Transactional
    public void deleteFirstNameWithPersons(Long firstNameId) {
        List<GeneratedPerson> personsWithThisName = generatedPersonRepository.findByFirstNameId(firstNameId);

        for (GeneratedPerson person : personsWithThisName) {
            generatedPersonRepository.delete(person);
        }

        firstNameRepository.deleteById(firstNameId);
    }
}