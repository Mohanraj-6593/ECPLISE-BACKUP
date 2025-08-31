package Programs;

import java.util.Scanner;

public class iff {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
        System.out.print("Enter ur age: ");
        int age = s.nextInt();
        
        
        if(age>18)
        {
		System.out.println("Eligible");
        }
        else
        {
        	System.out.println("Not Eligible");	
        }
	}

}
