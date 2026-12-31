package com.inad.dummyobjects.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Constants used for type mapping and random generation settings.
 * <p>
 * This class holds string literals representing simple class names (in lowercase)
 * which are used to identify field types via reflection. It also contains
 * configuration for random data generation, such as the character set for strings
 * and the default size for collections.
 * </p>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Constants {

    /**
     * A string containing characters.
     * Used as the source characters for generating random strings.
     */
    public static final String LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ -";

    /**
     * Identifier for the primitive {@code int} type used during reflection-based field mapping.
     */
    public static final String INT = "int";
    /**
     * Identifier for the primitive {@code long} type used during reflection-based field mapping.
     */
    public static final String LONG = "long";
    /**
     * Identifier for the primitive {@code float} type used during reflection-based field mapping.
     */
    public static final String FLOAT = "float";
    /**
     * Identifier for the primitive {@code double} type used during reflection-based field mapping.
     */
    public static final String DOUBLE = "double";
    /**
     * Identifier for the primitive {@code boolean} type used during reflection-based field mapping.
     */
    public static final String BOOLEAN = "boolean";
    /**
     * Identifier for the {@link String} type used during reflection-based field mapping.
     */
    public static final String STRING = "string";
    /**
     * Identifier for the {@link Integer} type used during reflection-based field mapping.
     */
    public static final String INTEGER = "integer";
    /**
     * Identifier for the {@code BigDecimal} type used during reflection-based field mapping.
     */
    public static final String BIG_DECIMAL = "bigdecimal";
    /**
     * Identifier for the {@link java.util.Date} type used during reflection-based field mapping.
     */
    public static final String DATE = "date";
    /**
     * Identifier for the {@link java.time.Instant} type used during reflection-based field mapping.
     */
    public static final String INSTANT = "instant";
    /**
     * Identifier for the {@link java.sql.Timestamp} type used during reflection-based field mapping.
     */
    public static final String TIMESTAMP = "timestamp";
    /**
     * Identifier for the {@link java.time.LocalDate} type used during reflection-based field mapping.
     */
    public static final String LOCAL_DATE = "localdate";
    /**
     * Identifier for the {@link java.time.LocalDateTime} type used during reflection-based field mapping.
     */
    public static final String LOCAL_DATE_TIME = "localdatetime";
    /**
     * Identifier for the {@link java.time.LocalTime} type used during reflection-based field mapping.
     */
    public static final String LOCAL_TIME = "localtime";
    /**
     * The default number of elements to generate when populating a List.
     */
    public static final int SIZE_LIST = 3;
    /**
     * The opening angle bracket used for parsing generic type names.
     */
    public static final String MINUS_THAN = "<";
    /**
     * The closing angle bracket used for parsing generic type names.
     */
    public static final String MAJOR_THAN = ">";
    public static final String NAME = "name";
    public static final String LAST_NAME = "lastname";
    public static final String EMAIL = "email";
    public static final String PHONE = "phone";
    public static final String DEFAULT_PHONE = "55 5555 5555";
    /**
     * Sample first names used when generating values for name fields.
     */
    public static final String[] LIST_NAMES =
            {"Liam", "Olivia", "Noah", "Emma", "Oliver", "Charlotte", "James", "Amelia", "Elijah", "Sophia", "William",
                    "Isabella", "Henry", "Ava", "Lucas", "Mia", "Benjamin", "Evelyn", "Theodore", "Harper"};
    /**
     * Sample last names used when generating values for last-name fields.
     */
    public static final String[] LIST_LAST_NAMES =
            {"Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Rodriguez", "Martinez",
                    "Hernandez", "Lopez", "Gonzales", "Wilson", "Anderson", "Thomas", "Taylor", "Moore", "Jackson",
                    "Martin"};
    /**
     * Sample emails used when generating values for email fields.
     */
    public static final String[] LIST_EMAILS = {"liam.smith104@example.com", "olivia.johnson218@example.com", "noah" +
            ".williams352@example.com", "emma.brown489@example.com", "oliver.jones512@example.com",
            "charlotte.garcia634@example.com", "james.miller741@example.com", "amelia.davis805@example.com",
            "elijah.rodriguez927@example.com", "sophia.martinez163@example.com", "william.hernandez279@example.com",
            "isabella.lopez394@example.com", "henry.gonzales418@example.com", "ava.wilson560@example.com",
            "lucas.anderson682@example.com", "mia.thomas735@example.com", "benjamin.taylor847@example.com",
            "evelyn.moore911@example.com", "theodore.jackson156@example.com", "harper.martin293@example.com"};
}
