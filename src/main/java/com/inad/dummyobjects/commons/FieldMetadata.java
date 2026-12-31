package com.inad.dummyobjects.commons;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FieldMetadata {

    private Class<?> clazz;
    private String name;
}
