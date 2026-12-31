package com.inad.dummyobjects.dto;

import lombok.Data;
import lombok.ToString;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 * Class representing a person with various attributes.
 */
@Data
@ToString
public class Person {

    /**
     * The name of the person.
     */
    private String name;
    /**
     * The last name of the person.
     */
    private String lastName;
    /**
     * The age of the person.
     */
    private Integer age;
    /**
     * The gender of the person.
     */
    private Boolean isMale;
    /**
     * The marital status of the person.
     */
    private boolean isSingle;
    /**
     * The height of the person in meters.
     */
    private long height;
    /**
     * The weight of the person in kilograms.
     */
    private double weight;
    /**
     * The date of birth of the person.
     */
    private Date birthDate;
    /**
     * The list of phones associated with the person.
     */
    private List<Phone> phones;
    /**
     * The email of the person.
     */
    private String email;
    /**
     * The person's local calendar date.
     */
    private LocalDate localDate;
    /**
     * The person's local time of day.
     */
    private LocalTime localTime;
    /**
     * The person's local date and time.
     */
    private LocalDateTime localDateTime;
    /**
     * The timestamp associated with the person.
     */
    private Timestamp timestamp;
}