package Exceptionhandling;

import java.util.Scanner;

public class tryandcatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE VALUE A:");
		int  a=s.nextInt();
		System.out.println("ENTER THE VALUE OF B:");
		int b=s.nextInt();
		System.out.println("ENTER THE VALUE OF D:");
		int c=s.nextInt();
		int d=0;
		try
		{
			d=a+b+c;
		}
			
    	catch(ArithmeticException e)
		{
			System.out.println(e);
		}
		System.out.println("Result="+d);
		System.out.println("Rest code....:");
		
		

	}

}
