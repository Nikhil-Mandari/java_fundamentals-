package com.java.fundamentals;

import java.util.Scanner;

public class TableCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\"Enter the table you need: \"");
        int tableNumber = scanner.nextInt();
        int result;
        int multi=1;
        while (multi <= 10){
            result = tableNumber*multi;
        System.out.println(tableNumber + " x " + multi + " = " + result );
        multi++;}

    }
}
