package ru.vladislav.naujava.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import ru.vladislav.naujava.entity.FirstName;

import java.util.List;

public interface FirstNameRepository extends CrudRepository<FirstName, Long> {
    @Query("FROM FirstName WHERE gender.code = :genderCode")
    List<FirstName> findByGenderCode(String genderCode);
}