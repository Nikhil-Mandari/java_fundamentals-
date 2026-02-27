package com.java.fundamentals;
import java.util.Scanner;
public class DiscountTaxCalculator {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Product Name : ");
        String Name = scanner.next();

        System.out.print("Enter Product id :");
        int id = scanner.nextInt();

        System.out.print("Quantity : ");
        int quantity = scanner.nextInt();

        boolean isAvailable = quantity <= 20;
        if (!isAvailable) {
            System.out.println("sorry its  not available");
            return;
        }

        System.out.print("price : ");
        double price = scanner.nextDouble();

        System.out.print("Discount :");
        float discount = scanner.nextFloat();

        System.out.println("GST :");
        Float gst = scanner.nextFloat();

        double totalAmount = quantity* price;
        double discountAmount =  totalAmount * discount / 100;
        double finalPrice = totalAmount-discountAmount;
        double gstAmount = finalPrice*gst/100;
        double finalPayableAmount = finalPrice+gstAmount;

        System.out.println("\n-----BILL DETAILS-----");

        System.out.println("Product Name :" +Name);
        System.out.println("Produc ID :" +id);
        System.out.println("Quantity :"+quantity);
        System.out.println("price :"+price);
        System.out.println("Dicount :"+discount);
        System.out.println("Enter GST Percent:"+gst);
        System.out.println("Total Amount:"+totalAmount);
        System.out.println("Discount Amount:"+discountAmount);
        System.out.println("Final Price:"+finalPrice);
        System.out.println("GST Percentage:"+gstAmount);
        System.out.println("Total Payable Amount:"+finalPayableAmount);

        System.out.println("-- THANK YOU VISIT AGAIN --");







    }
}
