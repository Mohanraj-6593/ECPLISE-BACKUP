package Oopsconcept;
class payment
{
	public void pay()
	{
		System.out.println("PAID:");
	}
	public void pay(int d)
	{
		System.out.println("paid="+d);
	}
	public void pay (int d,int e)
	{
		int f=d+e;
		System.out.println("paid="+f);
	}
	public void pay(int d, int e, int f)
	{
		int k=d+e+f;
		System.out.println("paid="+k);
	}	
	
	
	
	
}
class Polymorphism
{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		payment p1=new payment();
	    p1.pay(2,5);
		p1.pay(2);
		p1.pay(7,5,1);
		p1.pay(1,23);
	
		

	}
}