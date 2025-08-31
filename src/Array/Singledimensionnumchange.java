package Array;
import java.util.Scanner;

public class Singledimensionnumchange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int num[]=new int[5];
		System.out.println("ENTER THE VALUES:");
		
		
		for (int i=0; i<5; i++)
		{
				num[i]=s.nextInt();
		}
		
		for (int i=0; i<5; i++)
		{
				System.out.print(num[i]+ " ");
		}
		
		
		System.out.println("ENTER THE ABOVE VALUES:");
		int oldnum=s.nextInt();
		System.out.println("ENTER NEW NUMBER:");
		int newnum=s.nextInt();
		
		for (int i=0; i<5; i++)
		{
			if(num[i]==oldnum)
			{
				num[i]=newnum;
			}
			
		}
		
		
		for (int i=0; i<5; i++)
		{
				System.out.print(num[i]+ " ");
			}
			
		}

	}
