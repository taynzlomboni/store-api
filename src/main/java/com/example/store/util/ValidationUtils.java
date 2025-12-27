package com.example.store.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Collection;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ValidationUtils {

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static void validateNotNull(Object obj, String mensagem) {
        if (obj == null) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    public static void validatePositive(Number number, String mensagem) {
        if (number == null || number.doubleValue() <= 0) {
            throw new IllegalArgumentException(mensagem);
        }
    }
}
