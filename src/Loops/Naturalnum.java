package Loops;
import java.util.Scanner;

public class Naturalnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		System.out.println("ENTER ANY NUMBER:");
		int num=Sc.nextInt();
		int sum=0;
		for (int i=1; i<=num;i++ )
		{
			sum+=i;
		}

		
		System.out.println("NATURAL NUMBER="+sum);
	}

}
