package Loops;
import java.util.Scanner;

public class Factorialnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER ANY NUMBER:");
		int num=s.nextInt();
		int  sum=1;
		for (int i=1; i<=num; i++)
		{
			sum*=i;
		}
		System.out.println("NATURAL NUMBER="+sum);

	}

}
