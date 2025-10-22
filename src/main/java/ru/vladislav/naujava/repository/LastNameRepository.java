package ru.vladislav.naujava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.vladislav.naujava.entity.LastName;

public interface LastNameRepository extends CrudRepository<LastName, Long> {
}