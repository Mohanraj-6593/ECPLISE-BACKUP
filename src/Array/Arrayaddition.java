package Array;
import java.util.Scanner;

public class Arrayaddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("ENTER 5 VALUES:");
		
		for (int i=0; i<5; i++)
		{
			a[i]=s.nextInt();

		}
		
		int b[]=new int[5];
		System.out.println("ENTER THE 5 VALUES:");
		
        for (int i=0; i<5; i++)
		{
			b[i]=s.nextInt();

		}
        
      
        int c[]=new int[5];
        
        for (int i=0; i<5; i++)
        {
        	c[i]=a[i]+b[i];
        
        }
        for (int i=0; i<5; i++)
        {
        	System.out.println("C="+c[i]);
        }
	}

}
