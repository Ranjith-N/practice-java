package com.practice;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapEx {
    private final ConcurrentHashMap<String, Integer> items = new ConcurrentHashMap<>();
//Update the stock for an item in a ConcurrentHashMap. 
    //If the item exists, add the new amount to the old one. If it doesn't, put the new amount in. Do it in one line of code.
    public void updateStock(String itemName, int amount) {
    	items.merge(itemName, amount, Integer::sum);
    //	items.compute
        // Implement this using a thread-safe atomic method 
        // Hint: Look at ConcurrentHashMap's compute methods or merge
    }
}