package Programs;

import java.util.Scanner;

public class ifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("enter any numbers:");
		int number=s.nextInt();
		if(number<=50)
		{
			System.out.println("THANK YOU");
		}
		else
		{
			System.out.println("OVERLOAD");
		}
	}

}