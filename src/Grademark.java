       import java.util.Scanner;
       
		public class Grademark
		{
		public static void main(String arg[])
		{
		Scanner s=new Scanner(System.in);
		System.out.println("enter the Tamil mark");
		int Tamil;
		Tamil =s.nextInt();
		System.out.println("Tamil ="+Tamil);
		System.out.println("enter the English mark ");
		int English ;
		English =s.nextInt();
		System.out.println("English ="+English );
		System.out.println("enter the Maths mark");
		int Maths ;
		Maths =s.nextInt();
		System.out.println("Maths ="+Maths);
		System.out.println("enter the Science mark ");
		int Science ;
		Science =s.nextInt();
		System.out.println("Science ="+Science );
		System.out.println("enter the Socialscience mark");
		int Socialscience ;
		Socialscience =s.nextInt();
		System.out.println("Socialscience ="+Socialscience );
		int Total=Tamil+English+Maths+Science+Socialscience;
		System.out.println("Total="+Total);
		int avg = Total/5;
		System.out.println("Average="+avg);
		System.out.print("Enter your score");
        //
		if (avg>=91 && avg<=100)
		{
            System.out.println("Grade: A");
        }
		else if (avg >=81 && avg<=90) 
		{
            System.out.println("Grade: B");
        }
		else if (avg >=71 && avg<=80)
		{
            System.out.println("Grade: C");
        }
		else if (avg >=61 && avg <=70)
		{
            System.out.println("Grade: D");
        } 
		else  
		{
            System.out.println("Grade: E");
        }
		}
		}
