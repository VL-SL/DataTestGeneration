package ru.vladislav.naujava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.vladislav.naujava.entity.PhoneCode;
import java.util.List;

public interface PhoneCodeRepository extends CrudRepository<PhoneCode, Long> {
    // Метод с использованием Query Lookup Strategies (Or)
    List<PhoneCode> findByCountryCodeOrOperatorCode(String countryCode, String operatorCode);
}