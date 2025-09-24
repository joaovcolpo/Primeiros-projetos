package Main;

import java.util.Scanner;

import Entities.Calculator;

public class System_Calculator {

	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Calculator calc = new Calculator();

	        int option;

	        do {
	            System.out.println("\n==== CALCULATOR ====");
	            System.out.println("1 - Addition");
	            System.out.println("2 - Subtraction");
	            System.out.println("3 - Multiplication");
	            System.out.println("4 - Division");
	            System.out.println("5 - Exit");
	            System.out.print("Choose an option: ");
	            option = sc.nextInt();

	            if (option >= 1 && option <= 4) {
	                System.out.print("Enter first number: ");
	                double num1 = sc.nextDouble();
	                System.out.print("Enter second number: ");
	                double num2 = sc.nextDouble();

	                double result = 0;

	                switch (option) {
	                    case 1 -> result = calc.add(num1, num2);
	                    case 2 -> result = calc.subtract(num1, num2);
	                    case 3 -> result = calc.multiply(num1, num2);
	                    case 4 -> {
	                        try {
	                            result = calc.divide(num1, num2);
	                        } catch (IllegalArgumentException e) {
	                            System.out.println(e.getMessage());
	                            continue;
	                        }
	                    }
	                }

	                System.out.println("Result: " + result);
	            } else if (option == 5) {
	                System.out.println("Exiting...");
	            } else {
	                System.out.println("Invalid option! Try again.");
	            }

	        } while (option != 5);

	        sc.close();
	    }
	}