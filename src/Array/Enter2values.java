package Array;
import java.util.Scanner;

public class Enter2values {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int a[]=new int[7];
		System.out.println("ENTER 7 VALUES:");
		for (int i=0; i<7; i++)
		{
			a[i]=s.nextInt();

		}
		int b[]=new int[5];
		System.out.println("ENTER THE 5 VALUES:");
        for (int i=0; i<5; i++)
		{
			b[i]=s.nextInt();

		}
        for (int i=0; i<7; i++)
		{
        	System.out.println("VALUES="+a[i]);

		}
        for (int i=0; i<5; i++)
		{
			System.out.println("values="+b[i]);

		}
		

	}

}
