package com.practice.recursion;

public class Recursion1 {
	
	public static void main(String a[]) {
		print(0);
	}
	
	public static void print(int i) {
		System.out.println(i);

		if(i==5) {
			return;
		}
		print(i+1);
	}

}
