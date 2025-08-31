package Task;
import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER ANY NUMBER:");
		int num=s.nextInt();
		
		if (num%2==0)
		{
			System.out.println("ODD");
		}
		else
		{
			System.out.println("EVEN");
		}

	}

}
