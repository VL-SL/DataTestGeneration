package ru.vladislav.naujava.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.vladislav.naujava.entity.City;
import java.util.List;

@RepositoryRestResource
public interface CityRepository extends CrudRepository<City, Long> {
    // Метод с использованием Query Lookup Strategies (And)
    List<City> findByNameAndCountry(String name, String country);
}