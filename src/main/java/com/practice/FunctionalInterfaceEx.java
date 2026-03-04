package com.practice;

import java.util.ArrayList;
import java.util.List;

// 1. Define the Functional Interface
@FunctionalInterface
interface Validator<T> {
    boolean validate(T t);
}

public class FunctionalInterfaceEx {

    // 2. The generic filter method
    public static <T> List<T> filter(List<T> items, Validator<T> validator) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (validator.validate(item)) { // Using the functional interface
                result.add(item);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 10, 15, 20, 25);
        
        // 3. Using it with a Lambda
        List<Integer> largeNumbers = filter(numbers, n -> n > 12);
        
        System.out.println(largeNumbers); // Output: [15, 20, 25]
    }
}