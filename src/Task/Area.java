package Task;
import java.util.Scanner;

public class Area {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		    Scanner Sc = new Scanner(System.in);
	        System.out.println("Enter the length of a side of the square: ");
	        int sideLength = Sc.nextInt();
	        int area = sideLength * sideLength;
	        int perimeter = 4 * sideLength;
	      
	            System.out.println("Area = " + area);
	            System.out.println("Perimeter = " + perimeter);
	       
	}

}
