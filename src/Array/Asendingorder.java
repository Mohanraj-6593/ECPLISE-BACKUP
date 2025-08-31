package Array;
import java.util.Scanner;

public class Asendingorder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int arr[]=new int[4];
		System.out.println("ENTER THE NUMBER:");
		for (int i=0; i<4; i++)
		{	
		
			arr[i]=s.nextInt();
		
		}

		
		
		
		for (int i=0; i<4; i++)
		{
			for (int j=i+1; j<4;  j++)
			{
				 if (arr[i] < arr[j]) 
				 {
	                   int  c= arr[i];
	                    arr[i] = arr[j];
	                    arr[j] = c;
	                    
	                }
			}
		}
			for (int i=0; i<4; i++)
			{	
			
			System.out.println(arr[i]);
			}

	}
	}



