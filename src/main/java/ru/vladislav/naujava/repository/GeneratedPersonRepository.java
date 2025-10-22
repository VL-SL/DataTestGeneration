package ru.vladislav.naujava.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import ru.vladislav.naujava.entity.GeneratedPerson;
import java.util.List;

public interface GeneratedPersonRepository extends CrudRepository<GeneratedPerson, Long> {

    List<GeneratedPerson> findByHouseNumberAndApartmentNumber(String houseNumber, String apartmentNumber);

    @Query("FROM GeneratedPerson WHERE firstName.id = :firstNameId")
    List<GeneratedPerson> findByFirstNameId(Long firstNameId);
}