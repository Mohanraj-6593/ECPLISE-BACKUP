import java.util.Scanner;

public class TrainTicket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		String from1="coimbatore";
		String from;
		System.out.println("WRITE TO DESTINATION FROM");
		from=s.next();
		String to1="chennai";
		String to;
		System.out.println("REACHED DEDSTINATION");
		if ( to1 == to && from1 == from)
		{
			System.out.println("CONTINUE");
		}
		else
		{
			System.out.println("REJECT");
		}
		System.out.println("enter the HOW MANY MEMBERS");
		int members;
		members=s.nextInt();
		

	}

}
