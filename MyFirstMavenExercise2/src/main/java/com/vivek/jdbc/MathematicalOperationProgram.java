package com.vivek.jdbc;

import java.util.Scanner;

//Class with Encapsulation for operations
class Calculator {

 private double num1;
 private double num2;

 // Constructor to initialize numbers
 public Calculator(double num1, double num2) {
     this.num1 = num1;
     this.num2 = num2;
 }

 // Method for Addition
 public double add() {
     return num1 + num2;
 }

 // Method for Subtraction
 public double subtract() {
     return num1 - num2;
 }

 // Method for Multiplication
 public double multiply() {
     return num1 * num2;
 }

 // Method for Division (with check)
 public double divide() {
     if (num2 == 0) {
         System.out.println("Cannot divide by zero.");
         return 0;
     } else {
         return num1 / num2;
     }
 }
}

public class MathematicalOperationProgram {
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     // Input Numbers
     System.out.print("Enter first number: ");
     double number1 = scanner.nextDouble();

     System.out.print("Enter second number: ");
     double number2 = scanner.nextDouble();

     // Create Calculator Object
     Calculator calc = new Calculator(number1, number2);

     // Display Menu
     System.out.println("Choose Operation:");
     System.out.println("1. Add");
     System.out.println("2. Subtract");
     System.out.println("3. Multiply");
     System.out.println("4. Divide");

     int choice = scanner.nextInt();

     // Perform Operation based on choice
     switch (choice) {
         case 1:
             System.out.println("Result: " + calc.add());
             break;
         case 2:
             System.out.println("Result: " + calc.subtract());
             break;
         case 3:
             System.out.println("Result: " + calc.multiply());
             break;
         case 4:
             System.out.println("Result: " + calc.divide());
             break;
         default:
             System.out.println("Invalid choice.");
     }

     scanner.close();
 }
}

