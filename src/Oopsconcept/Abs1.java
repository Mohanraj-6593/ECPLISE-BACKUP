package Oopsconcept;


interface fir
{
	public void data();
	public void info();
	
}

class Inter implements fir
{

	@Override
	public void data() {
		// TODO Auto-generated method stub
		System.out.println("Data method");
	}

	@Override
	public void info() {
		// TODO Auto-generated method stub
		System.out.println("info method");
	}
	
}

	


public class Abs1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Inter s1 = new Inter();
		s1.data();
		s1.info();
		
		
	}

}
