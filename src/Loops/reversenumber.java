package Loops;
import java.util.Scanner;

public class reversenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner (System.in);
		System.out.println("ENTER THE NUMBER:");
		int num=s.nextInt();
		int reverse=0;
		int d;
		while (num>0)
		{
		d=num%10;
		reverse=(reverse*10)+d;
		num=num/10;
		}
		System.out.println(reverse);
		}
}