package ru.vladislav.naujava.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.vladislav.naujava.entity.LastName;

@RepositoryRestResource
public interface LastNameRepository extends CrudRepository<LastName, Long> {
}