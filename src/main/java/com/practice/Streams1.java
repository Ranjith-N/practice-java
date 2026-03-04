package com.practice;

import java.util.*;
import java.util.stream.Collectors;
	
class Transaction {
	String catogery;
	Double amount;
	String currency;
	
	public Transaction(String catogery, Double amount, String currency) {
		super();
		this.catogery = catogery;
		this.amount = amount;
		this.currency = currency;
	}
	public String getCatogery() {
		return catogery;
	}
	public void setCatogery(String catogery) {
		this.catogery = catogery;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	
	
}
	public class Streams1 {
		
	
	    public static void main(String[] args) {
	        List<Transaction> transactions = List.of(
	            new Transaction("Electronics", 600.0, "USD"),
	            new Transaction("Electronics", 200.0, "USD"),
	            new Transaction("Groceries", 150.0, "USD"),
	            new Transaction("Groceries", 400.0, "USD"),
	            new Transaction("Travel", 1000.0, "EUR"), // Should be ignored (wrong currency)
	            new Transaction("Books", 100.0, "USD")    // Should be ignored (sum < 500)
	        );
	
	        Streams1 processor = new Streams1();
	        Map<String, Double> result = processor.processTransactions(transactions);
	        
	        System.out.println(result); 
	        // Expected output: {Electronics=800.0, Groceries=550.0}
	    }
	
	    public Map<String, Double> processTransactions(List<Transaction> transactions) {
	    	Map<String, Double> result = transactions.stream()
	    									.filter(t->t.getCurrency().equals("USD"))
	    									.collect(Collectors.groupingBy(Transaction::getCatogery, Collectors.summingDouble(Transaction::getAmount)))
	    									.entrySet().stream().filter(s->s.getValue()>500)
	    									.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	    	
	    	//second approach
	    	result = transactions.stream()
	        .filter(t -> "USD".equals(t.getCurrency()))
	        .collect(Collectors.collectingAndThen(
	            Collectors.groupingBy(
	                Transaction::getCatogery, 
	                Collectors.summingDouble(Transaction::getAmount)
	            ),
	            // The finisher function: take the map and filter it
	            map -> {
	                map.entrySet().removeIf(entry -> entry.getValue() <= 500.0);
	                return map;
	            }
	        ));
	        return result; 
	    }
	}
	



