package Array;
import java.util.Scanner;

public class Arraychangenum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int num[][]=new int[3][3];
		System.out.println("ENTER ARRAY VALUES:");
		
		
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
		
		
		
		System.out.println("ENTER ANY NUMBER FROM ABOVE:");
		int oldnum=s.nextInt();
       
        System.out.println("ENTER NEW NUMBER:");
        int newnum=s.nextInt();
        
        for (int i=0; i<3; i++)
        {
        	for (int j=0; j<3; j++)
        	{
        		if (num[i][j]==oldnum)
        		{
        			num[i][j]=newnum;
        		}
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
