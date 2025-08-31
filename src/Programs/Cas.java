package Programs;
import java.util.Scanner;

public class Cas {
       public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int c;
		System.out.println("ENTER THE FIRST NUM:");
		int a=s.nextInt();
		System.out.println("ENTER THE SECOND NUM:");
        int b=s.nextInt();
        System.out.println("1.ADDITION:");
        System.out.println("2.SUBRACTION:");
        System.out.println("3.MULTIPLICATION:");
        System.out.println("4.DIVISION:");
        System.out.println("CHOOSE ANY Choice:");
		int num = s.nextInt(); 
        
        switch(num)
		{
    	case 1:
    		 c=a+b;
		    System.out.println("Result="+c);
		break;
      	case 2:
      		c=a-b;
		    System.out.println("Result="+c);
		break;
	   case 3:
		   c=a*b;
		   System.out.println("Result="+c);
		break;
	   case 4:
		    c=a/b;
		   System.out.println("a/b");
		break;
	   default:
			System.out.println("ENTER BETWEEN 1 TO 4");

	}

}
}