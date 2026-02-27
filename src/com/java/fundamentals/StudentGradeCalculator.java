package com.java.fundamentals;

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Student Id no: ");
        int id = scanner.nextInt();
        System.out.print("English marks: ");
        int sub1 = scanner.nextInt();
        System.out.print("Maths marks: ");
        int sub2 = scanner.nextInt();
        System.out.print("social marks: ");
        int sub3 = scanner.nextInt();
        System.out.print("science marks: ");
        int sub4 = scanner.nextInt();
        System.out.print("physics marks: ");
        int sub5 = scanner.nextInt();

        double totalMarks = 500;
        double obtainedMarks = sub1 + sub2 + sub3 + sub4 + sub5;
        double percentage = (obtainedMarks / totalMarks) * 100;

        System.out.println("\n----STUDENT MARKS REPORT----");

        System.out.println("Name of the Student:" +name);
        System.out.println("Student Id no:" +id);
        System.out.println("Total marks : " + obtainedMarks);
        System.out.printf("Percentage: %.2f%%\n", percentage);

        boolean isFailed = false;

        if (sub1 < 35) {
            System.out.println("Failed in English");

        }
        if (sub2 < 35) {
            System.out.println("Failed in Maths");
            isFailed = true;
        }
        if (sub3 < 35) {
            System.out.println("Failed in Social");
            isFailed = true;
        }
        if (sub4 < 35) {
            System.out.println("Failed in Science");
            isFailed = true;
        }
        if (sub5 < 35) {
            System.out.println("Failed in Physics");
            isFailed = true;
        }
        if (isFailed) {
            System.out.println("Result : Fail");
        }else if (percentage >= 90) {
            System.out.println("A Grade");
        } else if (percentage >= 80) {
            System.out.println("B Grade");
        } else if (percentage >= 70) {
            System.out.println("C Grade");
        } else if (percentage>=60){
            System.out.println("D Grade");
        } else{
            System.out.println("Fail");
        }



        }


    }


