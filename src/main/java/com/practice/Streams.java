package com.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streams {

	public static void main(String[] args) {
		mergeAndSort();
		stringFrequency();
	}
	
	public static void  mergeAndSort() {
		List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
		List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);
		List<Integer> mergedList = Stream.concat(list1.stream(), list2.stream())
				.sorted((a, b) -> {
			        // Example: Even numbers first, then odd numbers
			        if (a % 2 == 0 && b % 2 != 0) return -1;
			        if (a % 2 != 0 && b % 2 == 0) return 1;
			        return a.compareTo(b); // Then sort naturally
			    })
		                                .collect(Collectors.toList());
		System.out.println("mergeAndSort : "+ mergedList);
	}
	
	public static void stringFrequency() {
				List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", 
		                "banana", "apple");
		Map<String, Long> wordFrequency = words
		.stream()
		.collect(Collectors
		.groupingBy((a) -> { return a;}, Collectors.counting())
		);
		System.out.println(" String frequency : "+ wordFrequency);
	}

}
