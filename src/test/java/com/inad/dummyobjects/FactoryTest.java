package com.inad.dummyobjects;

import com.inad.dummyobjects.dto.PersonRecord;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FactoryTest {

    @Test
    @DisplayName("Factory.create(Class) should populate all supported fields correctly")
    void createObjectTest() {
        final DummyDto dto = Factory.create(DummyDto.class);

        assertNotNull(dto, "Created object should not be null");

        verifyPrimitives(dto);
        verifyWrappersAndString(dto);
        verifyDateTimeTypes(dto);
        verifyEnum(dto);
        verifyNestedObject(dto);
        verifyList(dto);
    }

    private static void verifyPrimitives(final DummyDto dto) {
        assertTrue(dto.getIntVal() >= 1, "intVal should be >= 1");
        assertTrue(dto.getLongVal() >= 100L, "longVal should be >= 100");
        assertTrue(dto.getFloatVal() >= 10f, "floatVal should be >= 10.0");
        assertTrue(dto.getDoubleVal() >= 1.0, "doubleVal should be >= 1.0");
    }

    private static void verifyWrappersAndString(final DummyDto dto) {
        assertNotNull(dto.getStringVal(), "String field should not be null");
        assertFalse(dto.getStringVal().isEmpty(), "String field should not be empty");

        assertNotNull(dto.getIntegerWrapper(), "Integer wrapper should not be null");
        assertNotNull(dto.getLongWrapper(), "Long wrapper should not be null");
        assertNotNull(dto.getFloatWrapper(), "Float wrapper should not be null");
        assertNotNull(dto.getDoubleWrapper(), "Double wrapper should not be null");
        assertNotNull(dto.getBooleanWrapper(), "Boolean wrapper should not be null");

        assertNotNull(dto.getBigDecimalVal(), "BigDecimal field should not be null");
    }

    private static void verifyDateTimeTypes(final DummyDto dto) {
        assertNotNull(dto.getDateVal(), "Date field should not be null");
        assertNotNull(dto.getInstantVal(), "Instant field should not be null");
        assertNotNull(dto.getTimestampVal(), "Timestamp field should not be null");
        assertNotNull(dto.getLocalDateVal(), "LocalDate field should not be null");
        assertNotNull(dto.getLocalDateTimeVal(), "LocalDateTime field should not be null");
        assertNotNull(dto.getLocalTimeVal(), "LocalTime field should not be null");
    }

    private static void verifyEnum(final DummyDto dto) {
        assertNotNull(dto.getEnumVal(), "Enum field should not be null");
        assertTrue(dto.getEnumVal() == TestEnum.ITEM_1 || dto.getEnumVal() == TestEnum.ITEM_2,
                "Enum value should be one of the defined constants");
    }

    private static void verifyNestedObject(final DummyDto dto) {
        assertNotNull(dto.getInnerDto(), "Nested object should not be null");
        assertNotNull(dto.getInnerDto().getName(), "Nested object's fields should be populated");
    }

    private static void verifyList(final DummyDto dto) {
        assertNotNull(dto.getListDto(), "List field should not be null");
        assertFalse(dto.getListDto().isEmpty(), "List should not be empty");
        assertNotNull(dto.getListDto().get(0), "List elements should not be null");
        assertNotNull(dto.getListDto().get(0).getName(), "List element fields should be populated");
    }

    @Test
    @DisplayName("Factory.create(Class, int) should create a list of objects of specific size")
    void createListTest() {
        int size = 5;
        final List<DummyDto> list = Factory.create(DummyDto.class, size);

        assertNotNull(list, "Resulting list should not be null");
        assertEquals(size, list.size(), "List size should match the requested size");

        for (final DummyDto item : list) {
            assertNotNull(item, "List items should not be null");
            assertNotNull(item.getStringVal(), "List items should have populated fields");
            assertNotNull(item.getInnerDto(), "List items should have populated nested objects");
        }
    }

    @Test
    @DisplayName("Factory.create(Class) should create a Record")
    public void createRecordTest() {
        final PersonRecord personRecord = Factory.create(PersonRecord.class);
        assertNotNull(personRecord, "Record should not be null");
        assertNotNull(personRecord.name(), "Record should not be null");
        assertNotNull(personRecord.birthDate(), "Record should not be null");
        assertNotNull(personRecord.lastName(), "Record should not be null");
        assertNotNull(personRecord.phones(), "Record should not be null");
        assertNotNull(personRecord.phones().get(0).getPhoneNumber(), "Record should not be null");
        assertNotNull(personRecord.phones().get(0).getPhoneType(), "Record should not be null");

    }

    public enum TestEnum {
        ITEM_1, ITEM_2
    }

    // Inner static class to be used as a nested object type
    public static class InnerDto {
        private String name;
        private int number;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getNumber() {
            return number;
        }

        public void setNumber(int number) {
            this.number = number;
        }
    }

}