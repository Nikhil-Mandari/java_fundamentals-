package com.java.fundamentals;

import java.util.Scanner;

public class PrimitiveDataTypes {
    static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Enter Name: ");
        String name = scanner.next();
        System.out.print("Enter Employee ID:");
        int id = scanner.nextInt();
        System.out.print("Enter Deportment:");
        String department = scanner.next();
        System.out.print("Enter Contact number:" );
        long contactNumber = scanner.nextLong();
        System.out.print(" Salary:");
        double salary = scanner.nextDouble();
        System.out.print("Tax Percentage");
        float Tax = scanner.nextFloat();
        System.out.print("Years Of Experience:");
        int experience = scanner.nextInt();

        System.out.println(" -: USER DETAILS :-");

        System.out.println(name);

        System.out.println(id);

        System.out.println(department);

        System.out.println(contactNumber);

        System.out.println(salary);

        System.out.println(Tax);

        System.out.println(experience);


    }

}
