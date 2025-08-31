package Oopsconcept;
import java.util.Scanner;




class A
{
	int rollnum;
	String name;
	String dept="ece";
	double mark;
public void display()
	{
		System.out.println("class A");
	}
}


class B extends A
{
int rollnum1;
String name1;
String dept1;
double mark;
public void display()
{
System.out.println("class B");	
}

}


public class Inheritance {

public static void main(String[] args) {
	
	A j1 = new A();
	Scanner scan = new Scanner(System.in);
	B j2 = new B();
	System.out.println("ENTER THE ROLL NUM:");
	j1.rollnum= scan.nextInt();
	System.out.println("ENTER THE NAME:");
	j1.name= scan.next();
	System.out.println("ENTER THE DEPT:");
	j1.dept=scan.next();
	System.out.println("ENTER THE MARK:");
	j1.mark=scan.nextDouble();
	
	System.out.println("ENTER THE ROLL NUM1:");
	j2.rollnum1=scan.nextInt();
	System.out.println("ENTER THE NAME1:");
	j2.name=scan.next();
	System.out.println("ENTER THE DEPT1:");
	j2.dept1=scan.next();
	System.out.println("ENTER THE MARK:");
	j2.mark=scan.nextDouble();
	
	j1.display();
	
		System.out.println("j1rollnum="+j1.rollnum);
		System.out.println("j1.name="+j1.name);
		System.out.println("j1.dept="+j1.dept);
		System.out.println("j1.mark="+j1.mark);
		System.out.println("j2.rollnum="+j2.rollnum);
		System.out.println("j2.name="+j2.name);
		System.out.println("j2.dept="+j2.dept);
		System.out.println("j2.mark="+j2.mark);
		
		
	
	
}
}
