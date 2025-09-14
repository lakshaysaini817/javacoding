package com.lakshay.Day39;

public class SumEvenNos {
    public static void main(String[] args){
        int sum=0;
        int i=1;
        while(i<=20){
            if(i%2==0){
                sum+=i;
            }
            i++;
        }
        System.out.println("Sum of even numbers: " + sum);

    }
}
