package com.practice.recursion;

//1. Reverse a String (The Recursion Warm-up)
//Problem: Write a function that takes a string and returns it reversed.
//
//The Twist: Do it iteratively (using a StringBuilder or char[]) and then try it recursively.
//
//Hint: For recursion, the reverse of "Java" is the reverse of "ava" + "J".

public class StringReversal {

	public static void main(String[] args) {
		System.out.println(reverseString("ranjith"));

	}
	
	private static String reverseString(String s) {
		System.out.println(s);
		char[] c= s.toCharArray();
		if(c.length == 2) {
			char t = c[0];
			c[0] = c[1];
			c[1]= t;
			System.out.println("asdasda: "+new String(c));
			return new String(c);
		}else if (c.length ==1) {
			return new String(c);
		}
		
		int l = c.length;
		
		return reverseString(s.substring(1, l))+c[0];
		
		
	}

}
