package com.practice.dsa;
import java.util.Arrays;
public class BinarySearch {
	
	public static void main(String[] args) {
		int[] a = {1,2,3,4,5,6,7,8,9};
		
		System.out.println(searchIndex(a, 10, 0, a.length-1));
		
		
	}
	
	public static Integer searchIndex(int[] a, int num, int start, int end) {
	    // 1. Base Case: If the range collapses, the number isn't here
	    if (start > end) {
	        return -1; 
	    }

	    int middleIndex = start + (end - start) / 2;

	    if (a[middleIndex] == num) {
	        return middleIndex;
	    } else if (a[middleIndex] > num) {
	        // 2. Target is smaller: Look in the LEFT half (start to mid-1)
	        return searchIndex(a, num, start, middleIndex - 1);
	    } else {
	        // 3. Target is larger: Look in the RIGHT half (mid+1 to end)
	        return searchIndex(a, num, middleIndex + 1, end);
	    }
	}

}
