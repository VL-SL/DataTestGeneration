package ru.vladislav.naujava.сontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.vladislav.naujava.entity.FirstName;
import ru.vladislav.naujava.entity.GeneratedPerson;
import ru.vladislav.naujava.repository.FirstNameRepository;
import ru.vladislav.naujava.repository.GeneratedPersonRepository;

import java.util.List;

@RestController
@RequestMapping("/api/custom")
public class CustomQueryController {

    private final FirstNameRepository firstNameRepository;
    private final GeneratedPersonRepository generatedPersonRepository;

    @Autowired
    public CustomQueryController(FirstNameRepository firstNameRepository,
                                 GeneratedPersonRepository generatedPersonRepository) {
        this.firstNameRepository = firstNameRepository;
        this.generatedPersonRepository = generatedPersonRepository;
    }

    @GetMapping("/first-names/by-gender")
    public List<FirstName> getFirstNamesByGenderCode(@RequestParam String genderCode) {
        return firstNameRepository.findByGenderCode(genderCode);
    }

    @GetMapping("/persons/by-address")
    public List<GeneratedPerson> getPersonsByHouseNumberAndApartmentNumber(
            @RequestParam String houseNumber,
            @RequestParam String apartmentNumber) {
        return generatedPersonRepository.findByHouseNumberAndApartmentNumber(houseNumber, apartmentNumber);
    }

    @GetMapping("/persons/by-first-name/{firstNameId}")
    public List<GeneratedPerson> getPersonsByFirstNameId(@PathVariable Long firstNameId) {
        return generatedPersonRepository.findByFirstNameId(firstNameId);
    }
}