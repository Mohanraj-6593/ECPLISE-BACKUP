package Loops;
import java.util.Scanner;

public class Primenumber{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER ANY NUMBER:");
		int num=s.nextInt();
		int c=0;
		for (int i=1; i<=num; i++)
		{
			if (num%i==0)
			{
		System.out.println(i+"");
			c++;
			}
		}
		
    	System.out.println("count="+c);
					
		if ( c==2)
		{
			System.out.println("PRIME NUMBER");
		}
		else
		{
			System.out.println("NOT A PRIME NUMBER");
		}
	}
}
