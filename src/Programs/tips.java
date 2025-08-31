package Programs;
import java.util.Scanner;

public class tips 
{
    	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("enter the tips:");
		int tips=s.nextInt();
		if (tips>=30)
		{
			System.out.println("THANK YOU");
		}
		else 
		{
			var r=30-tips;
			System.out.println(" NEED MORE THEN TIPS="+r);
			
		}
	}

}