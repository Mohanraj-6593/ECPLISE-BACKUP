package Array;
import java.util.Scanner;

public class Maximumnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("ENTER THE NUMBER:");
		int arr[]=new int[4];
		int max=s.nextInt();
		
		
		for(int i=0; i<4; i++)
		{
			arr[i] = s.nextInt();
			
		
			{
			if(max < arr[i])
			{
				max =arr[i];
			}
			}
		}
		System.out.println("THE MAXIMUM NUMBER :" +max);

	}

}
