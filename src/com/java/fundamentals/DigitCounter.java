package com.java.fundamentals;
import java.util.Scanner;
public class DigitCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int num = scanner.nextInt();
        int count = 0;
        while (num > 0) {
                System.out.println(num);
                count = count+1;
                num =num / 10;
            }
        System.out.println("digits : " + count);
    }
}