package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

//@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		int num1, num2, sum=0;

		//SpringApplication.run(DemoApplication.class, args);
		Scanner sc= new Scanner(System.in);
		System.out.println("Welcome to My calculator");
		System.out.println("Enter the operation: \n 1. +\n 2. -\n 3. *\n");
		int x=sc.nextInt();
		System.out.println("Enter the Value for Number 01");
		num1= sc.nextInt();
		System.out.println("Enter the Value for Number 02");
		num2= sc.nextInt();
		switch(x){
			case 1: {
				sum=num1+num2;
				System.out.println("The sum is "+sum);
				break;

			}
			case 2: {
				if(num1>num2){
					sum=num1-num2;
					System.out.println("The sum is "+sum);
					break;
				}
				else{

					System.out.println("negative error ");

				}
				break;

			}
			case 3: {
				sum=num1*num2;
				System.out.println("The sum is "+sum);
				break;
			}
			default: {
				System.out.println("Invalid Input");
				break;

			}
		}
	}

}
