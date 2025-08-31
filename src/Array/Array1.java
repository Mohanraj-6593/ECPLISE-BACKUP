package Array;
import java.util.Scanner;

public class Array1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int num[][] = new int[4][4];
		System.out.println("ENTER 4*4 MATRIX VALUES: first array");
		for (int i=0; i<4; i++)
		{
		for (int j=0; j<4; j++)
		{
		 num[i][j]=s.nextInt();
		}
		}
		for (int i=0; i<4; i++)
		{
		for (int j=0; j<4; j++)
		{
			System.out.print(num[i][j]+ " ");
		}
		System.out.println();
		}
		
		
		
		int num1[][]=new int[4][4];
		System.out.println("ENTER 4*4 MATRIX VALUES: second array");
		for (int i=0; i<4; i++)
		{
			for (int j=0; j<4; j++)
			{
				num1[i][j]=s.nextInt();
			}
		}
		for (int i=0; i<4; i++)
		{
			for (int j=0; j<4; j++)
			{
				System.out.print(num1[i][j]+ " ");
			}
			System.out.println();
		}
		
		
		
		int num2[][]=new int[4][4];
		System.out.println("RESULT:");
		for (int i=0; i<4; i++)
		{
			for(int j=0; j<4; j++)
			{
				num2[i][j]=num[i][j]+num1[i][j];
			}
		}
		for (int i=0; i<4; i++)
		{
			for (int j=0; j<4; j++)
			{
				System.out.print(num2[i][j]+ " ");
			}
			System.out.println();
		}

	}

}
