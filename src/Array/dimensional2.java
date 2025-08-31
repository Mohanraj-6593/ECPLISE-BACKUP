package Array;
import java.util.Scanner;

public class dimensional2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int num[][] = new int[3][3];
		System.out.println("Enter 3*3 Values:");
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
		System.out.println();
		}

	}
	

}
