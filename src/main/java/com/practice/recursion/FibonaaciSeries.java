package com.practice.recursion;

public class FibonaaciSeries {

	public static void main(String[] args) {
		System.out.println(fbSeriesLoop(5));
		System.out.println(fbSeriesRecurssion(10));

	}
	
	
	
	private static int fbSeriesLoop(int n) {
		
		int result = 0;
		int first = 0;
		int second = 1;
		for(int i=0; i<=n-3 ;i++) {
			result = first + second;
			first = second;
			second = result;
		}
		return result;
		
	}
	
	private static int fbSeriesRecurssion(int n) {
		
		if(n <=1) {
			return n;
		}
		return fbSeriesRecurssion(n-1) + fbSeriesRecurssion(n-2);
		
		
	}
	
	

}
