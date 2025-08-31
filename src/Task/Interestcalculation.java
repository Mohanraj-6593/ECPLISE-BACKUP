package Task;

import java.util.Scanner;

public class Interestcalculation {
	public static void main(String[] args) 
	{
        Scanner s= new Scanner(System.in);
        System.out.print("Enter the principal amount: ");
       
        int principal =s.nextInt();
        System.out.print("Enter the number of years: ");
        
        int years = s.nextInt();
        System.out.print("Enter the rate of interest: ");
        int rate;
         rate = s.nextInt();
        double simpleInterest = (principal * rate * years) / 100;
        double totalAmount = principal + simpleInterest;
        System.out.println("Simple Interest = " + simpleInterest);
        System.out.println("Total Net Amount = " + totalAmount);
	}
}
