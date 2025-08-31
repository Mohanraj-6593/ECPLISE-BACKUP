package Exceptionhandling;
import java.util.Scanner;

public class arrayExc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		int num[]=new int[4];
		System.out.println("ENTER THE VALUES:");
		
		
		for (int i=0; i<4; i++)
		{
			num[i]=s.nextInt();

		}
		try
		{
        for (int i=0; i<4; i++)
        {
        	System.out.println(num[i]);
        }
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
      finally {
    	  
      }
	}

}
