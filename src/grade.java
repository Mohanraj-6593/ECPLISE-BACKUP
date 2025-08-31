import java.util.Scanner;

public class grade {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		System.out.print("Enter your score");
		int score;
		Scanner s=new Scanner(System.in);
        int score = s.nextInt();
		if (score >=91)
		{
            System.out.println("Grade: A");
        }
		else if (score 90>=81) 
		{
            System.out.println("Grade: B");
        }
		else if (score 80>=71)
		{
            System.out.println("Grade: C");
        }
		else if (score70 >= 61)
		{
            System.out.println("Grade: D");
        } 
		else  
		{
            System.out.println("Grade: E");
        }


	}

}
