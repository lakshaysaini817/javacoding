package com.lakshay.Day39;

public class OddNumbers {
    public static void main(String[] args) {
        System.out.println("Odd numbers from 1 to 30:");
        for (int i = 1; i <= 30; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
    }
}
