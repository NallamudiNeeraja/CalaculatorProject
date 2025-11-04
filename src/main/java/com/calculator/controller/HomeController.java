package com.calculator.controller;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.calculator.services.Addition;
import com.calculator.services.Division;
import com.calculator.services.Multiplication;
import com.calculator.services.Subtraction;

@Controller
public class HomeController {
	
//@Autowired
	//private Addition a;
	
//	@Autowired
//	private Subtraction s;
	
	public void control() {
		
		boolean flag = true;
		
		while(flag) {
			System.out.println("=========================");
			System.out.println("Choose your option");
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");
			Scanner sc = new Scanner(System.in);
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 1: 	Addition a = new Addition();
						a.calc();
						break;
						
			case 2: 	Subtraction s = new Subtraction();
						s.calc();
						break;
						
			case 3:     Multiplication m = new Multiplication();
						m.calc();
						break;
						
			case 4:     Division d = new Division();
						d.calc();
						break;
						
			case 5:     flag=false;
						break;
			}
		}
	}
}









