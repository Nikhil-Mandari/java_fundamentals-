package com.java.fundamentals;

import java.util.Scanner;

public class SwitchTest {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. View Products");
        System.out.println("2. Add to Cart");
        System.out.println("3. view cart");
        System.out.println("4. Checkout");
        System.out.println("5.Exit");

        System.out.println("Enter choice : ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("product Section");
                break;
            case 2:
                System.out.println("Add to Cart");
                break;
            case 3:
                System.out.println("View Cart");
                break;
            case 4:
                System.out.println("Checkout");
                break;
            case 5:
                System.out.println("Exit");
                break;
            default:
                System.out.println("invalied option");


        }
    }

}
