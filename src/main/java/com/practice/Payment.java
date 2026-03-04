package com.practice;
// 1. Define the Sealed Interface
// Only the classes listed in 'permits' can implement this
public sealed interface Payment permits CreditCard, PayPal, Cash {}

// 2. Define the implementations as Records (concise and immutable)
record CreditCard(String cardNumber, String expiry) implements Payment {}
record PayPal(String email) implements Payment {}
record Cash(double amount) implements Payment {}

public class PaymentProcessor {
    public String process(Payment payment) {
        // 3. Pattern Matching for Switch (Java 17)
        return switch (payment) {
            case CreditCard c -> "Processing Card: " + c.cardNumber();
            case PayPal p     -> "Logging into PayPal: " + p.email();
            case Cash c       -> "Collecting Cash: $" + c.amount();
            // No 'default' needed because the compiler knows only 3 types exist!
        };
    }
}