import java.util.Scanner;

public class AtmProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int password=1234;
		int password1;
		int accountnumber=12744,acnumber;
		Scanner s=new Scanner(System.in);
		System.out.println("enter your account number");
		acnumber=s.nextInt();
		System.out.println("enter your password");
		password1=s.nextInt();
		if (accountnumber == acnumber && password == password1)
		{
			System.out.println("login correct");
		}
		else
		{
			System.out.println("check login");
		}

	}

}