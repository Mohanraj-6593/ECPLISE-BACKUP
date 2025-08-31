package Collections;

import java.util.Scanner;

class Java
{
int empno;
String name;
String dept ;

public void display()
{
	System.out.println("Java Class");
}
}


class mnp
{

	String name1;
	int employeid1;
	String location1;
	
}

public class obj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Java j1 = new Java();
	Scanner scan = new Scanner(System.in);
	Java j2 = new Java();
	System.out.println("Enter Empno;");
	j2.empno= scan.nextInt();
	System.out.println("Enter Empname;");
	j2.name= scan.next();
	
	mnp j3=new mnp();
	Scanner s=new Scanner(System.in);
	System.out.println("enter the name1:");
	j3.name1=scan.nextLine();
	System.out.println("ENTER THE EMPLOYEE ID:");
	j3.employeid1=scan.nextInt();
	System.out.println("LOCATION:");
	j3.location1=scan.nextLine();
	
	
	j1.empno=121;
	j1.name="Mohan";
	j1.dept="ECE";
	
	j1.display();
	System.out.println(j1.empno);
	System.out.println(j1.name);
	System.out.println(j1.dept);
	System.out.println(j2.empno);
	System.out.println(j2.name);
	
	
		
	}

}
