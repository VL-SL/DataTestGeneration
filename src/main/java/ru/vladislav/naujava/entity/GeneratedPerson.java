package ru.vladislav.naujava.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "generated_person")
public class GeneratedPerson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "first_name_id", nullable = false)
    private FirstName firstName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "last_name_id", nullable = false)
    private LastName lastName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "middle_name_id")
    private MiddleName middleName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "street_id", nullable = false)
    private Street street;

    @Column(name = "house_number", nullable = false, length = 10)
    private String houseNumber;

    @Column(name = "apartment_number", length = 10)
    private String apartmentNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "phone_code_id", nullable = false)
    private PhoneCode phoneCode;

    @Column(name = "phone_number", nullable = false, length = 15)
    private String phoneNumber;
}