package ru.vladislav.naujava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.vladislav.naujava.entity.Street;

public interface StreetRepository extends CrudRepository<Street, Long> {
}