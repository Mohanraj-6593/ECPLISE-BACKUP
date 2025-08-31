package Array;
import java.util.Scanner;

public class Minimumnumofarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE ARRAY VALUES");
		int arr[]=new int[4];
		int min=s.nextInt();
		
		
		for (int i=0; i>4; i++)
		{
			arr[i]=s.nextInt();
			
			if (min > arr[i])
			{
				min=arr[i];
			}
		}
		System.out.println("THE MINIMUM NUMBER IS:"+min);

	}

}
