package Oopsconcept;

class payfirst
{
	public void display()

{
		System.out.println("PAID FROM FIRST:");
		}
	}

class paysecond extends payfirst
{
	public void pay()
	{
		System.out.println("PAID FROM SECOND:");
	}
}

public class Overhiding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		paysecond p=new paysecond();
		p.pay();

	}

}
