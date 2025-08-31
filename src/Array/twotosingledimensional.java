package Array;
import java.util.Scanner;

public class twotosingledimensional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE VALUE:");
		int num[][]=new int[3][3];
		for (int i=0; i<3; i++)
		{
		for (int j=0; j<3; j++)
		{
		 num[i][j]=s.nextInt();
		}
		}
		
		
		for (int i=0; i<3; i++)
		{
		for (int j=0; j<3; j++)
		{
			System.out.print(num[i][j]+ " ");
		}
		
		}
		

	}

}
