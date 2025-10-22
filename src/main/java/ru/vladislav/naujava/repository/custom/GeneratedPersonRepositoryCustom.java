package ru.vladislav.naujava.repository.custom;

import ru.vladislav.naujava.entity.GeneratedPerson;
import java.util.List;

public interface GeneratedPersonRepositoryCustom {

    /**
     * Находит всех людей с заданным номером дома и квартиры используя Criteria API
     */
    List<GeneratedPerson> findByHouseNumberAndApartmentNumber(String houseNumber, String apartmentNumber);

    /**
     * Находит всех людей из заданного города используя Criteria API
     */
    List<GeneratedPerson> findByCityName(String cityName);
}