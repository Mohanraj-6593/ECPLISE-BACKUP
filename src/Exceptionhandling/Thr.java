package Exceptionhandling;

import java.util.Scanner;

public class Thr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter ur Age:");
		int age = scan.nextInt();
		if(age>=18)
		{
			System.out.println("Eligible for vote");
		}
		else
		{
		throw new ArithmeticException("Not eligible");	
	
		
		}
		
	}

}
