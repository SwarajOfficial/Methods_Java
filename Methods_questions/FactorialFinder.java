package com.Methods_questions;

public class FactorialFinder {
	 int factorial(int n) {
	        int fact = 1;
	        for (int i = 1; i <= n; i++) {
	            fact *= i;
	        }
	        return fact;

	 }
}