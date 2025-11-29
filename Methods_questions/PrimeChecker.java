package com.Methods_questions;

public class PrimeChecker {

    void checkPrime(int num) {

        if (num <= 1) {
            System.out.println(num + " is Not Prime");
            return;
        }

        boolean flag = true;

        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                flag = false;
                break;
            }
        }

        if (flag)
            System.out.println(num + " is Prime");
        else
            System.out.println(num + " is Not Prime");
    }

}
