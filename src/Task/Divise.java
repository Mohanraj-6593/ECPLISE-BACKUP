package Task;
import java.util.Scanner;

public class Divise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		System.out.println("ENTER ANY NUMBER:");
        int num=Sc.nextInt();
		if (num%3==0)
		{
			System.out.println("IT IS DIVISED BY 3:");
		}
		else
		{
			System.out.println(" NOT DIVISED BY 3:");
		}

	}

}
