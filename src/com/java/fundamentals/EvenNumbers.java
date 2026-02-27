package com.java.fundamentals;

import java.util.Scanner;

public class EvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Even Numbers upto :");
        int num = scanner.nextInt();
        int i=1;
        int sum=0;
         while (i <= num) {
             if (i % 2 == 0) {
                 System.out.println("Even Numbers : " + i);
                 sum = sum+i;
             }
             i++;


         }
        System.out.println("Sum of Even Numbers : "+sum);
    }
}
