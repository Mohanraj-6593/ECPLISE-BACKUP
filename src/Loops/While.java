package Loops;

public class While {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12357767;
		int count=0;
		while(num>0)
		{
			int d=num%10;
			System.out.println(d);
			num=num/10;
			count++;
		}

		
		System.out.println("count="+count);		
	}

}
