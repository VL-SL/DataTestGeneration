package ru.vladislav.naujava.repository.custom;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Repository;
import ru.vladislav.naujava.entity.City;
import ru.vladislav.naujava.entity.GeneratedPerson;
import java.util.List;

@Repository
public class GeneratedPersonRepositoryCustomImpl implements GeneratedPersonRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<GeneratedPerson> findByHouseNumberAndApartmentNumber(String houseNumber, String apartmentNumber) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<GeneratedPerson> query = cb.createQuery(GeneratedPerson.class);
        Root<GeneratedPerson> root = query.from(GeneratedPerson.class);

        Predicate houseNumberPredicate = cb.equal(root.get("houseNumber"), houseNumber);
        Predicate apartmentNumberPredicate = cb.equal(root.get("apartmentNumber"), apartmentNumber);

        query.where(cb.and(houseNumberPredicate, apartmentNumberPredicate));

        return entityManager.createQuery(query).getResultList();
    }

    @Override
    public List<GeneratedPerson> findByCityName(String cityName) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<GeneratedPerson> query = cb.createQuery(GeneratedPerson.class);
        Root<GeneratedPerson> root = query.from(GeneratedPerson.class);

        Join<GeneratedPerson, City> cityJoin = root.join("city");

        Predicate cityNamePredicate = cb.equal(cityJoin.get("name"), cityName);

        query.where(cityNamePredicate);

        return entityManager.createQuery(query).getResultList();
    }
}