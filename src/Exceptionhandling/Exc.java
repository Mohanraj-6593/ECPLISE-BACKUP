package Exceptionhandling;

import java.util.Scanner;

public class Exc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter First Number:");
		int a= scan.nextInt();
		
		System.out.println("Enter Second Number:");
		int b= scan.nextInt();
		int c=0;
		try
		{
		c=a/b ;
		}
		catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		System.out.println("Result="+c);
		System.out.println("Rest code....:");
		
	}

}
