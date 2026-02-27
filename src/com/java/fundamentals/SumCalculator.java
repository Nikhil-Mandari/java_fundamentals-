package com.java.fundamentals;

import java.util.Scanner;

public class SumCalculator {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         System.out.println("Enter Natural number : ");
         int naturalNumber = scanner.nextInt();
         int i=1;
         int sum = 0;
         while (i <= naturalNumber ) {
             sum = sum+i;
             i++;
         }
         System.out.println("Sum of Natural Numbers : "+sum);

    }
}
