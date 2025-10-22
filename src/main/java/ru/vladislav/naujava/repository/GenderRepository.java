package ru.vladislav.naujava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.vladislav.naujava.entity.Gender;

public interface GenderRepository extends CrudRepository<Gender, Long> {
}