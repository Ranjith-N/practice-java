package com.practice.recursion;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

//3. Balanced Parentheses (Stack Practice)
//Problem: Given a string containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
//
//Rules: Open brackets must be closed by the same type of brackets and in the correct order.
//
//Why it matters: This is how compilers (and your IDE) check for syntax errors in your Java code.

public class BalancedParantheses {

	public static void main(String[] args) {
		
		String s = "{[{()}]}]";
		String s1 = "()[}[]";
		System.out.println("isValid(s) : " + isValid(s));
		System.out.println("isValidWithStack("+s+") : "+ isValidWithStack(s1));
	}
	
	private static Map<Character, Character> data = new HashMap<Character, Character>();
	
	static { 
		data.put('(', ')');
		data.put('{', '}');
		data.put('[', ']');
	}
	
	//this only works for symmetrical braces;
	private static boolean isValid(String s) {
		System.out.println(s);
		if(s.length() == 1) {
			return false;
		}
		if(s.length() == 2) {
			System.out.println(s.charAt(0) == s.charAt(1));
			return data.get(s.charAt(0)) == s.charAt(1);
		}
		int l = s.length();
		System.out.println("ads"+s.charAt(0) +" "+ s.charAt(l-1));
		return isValid(s.substring(1,l-1)) && data.get(s.charAt(0)) == s.charAt(l-1);
	}
	
	private static boolean isValidWithStack(String s) {
		Stack<Character> stack = new Stack<Character>();
		
		for (char c : s.toCharArray()) {
			if(data.containsKey(c)) {
				stack.add(c);
			}else {
				if(stack.isEmpty()) {
					return false;
				}
				if(data.get(stack.pop()) == c) {
					continue;
				}else {
					return false;
				}
			}
		}
		return stack.isEmpty();
	}

}
