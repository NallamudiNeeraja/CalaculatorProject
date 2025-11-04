package com.calculator.services;

import java.util.Scanner;

public class Multiplication {
	
	public void calc() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number");
		double a = sc.nextDouble();
		System.out.println("Enter the second number");
		double b = sc.nextDouble();
		System.out.println("The multiplication of "+a +" and "+b + " is "+ (a*b));
	}
}
