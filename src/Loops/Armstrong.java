package Loops;
import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE NUMBER:");
		int num=s.nextInt();
		int sum=0;
		int t=num;
		while(num>0)
		{
			int d=num%10;
			int p=d*d*d;
			sum+=p;
//  System.out.println("sum+"=p);
			num=num/10;
		}
		if(sum==t)
		{
			System.out.println("IT WAS ARMSTRONG NUMBER");
		}
		else
		{
			System.out.println("IT IS NOT ARMSTRONG NUMBER");
		}

	}

}
