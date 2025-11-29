package com.Methods_questions;

public class LargestNumber {
	  int largest(int a, int b, int c) {
	        if (a >= b && a >= c)
	            return a;
	        else if (b >= c)
	            return b;
	        else
	            return c;
	    }
}
