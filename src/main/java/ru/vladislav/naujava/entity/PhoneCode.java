package ru.vladislav.naujava.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "phone_codes")
public class PhoneCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "country_code", nullable = false, length = 5)
    private String countryCode;

    @Column(name = "operator_code", nullable = false, length = 10)
    private String operatorCode;

    @Column(name = "region", length = 100)
    private String region;
}