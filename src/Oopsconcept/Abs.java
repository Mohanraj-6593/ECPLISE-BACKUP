package Oopsconcept;


abstract class fi {

	abstract public void dis();


}
class si extends fi
{
	 public void dis() {
		 System.out.println("Method");
	 }
	
}




public class Abs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	si s = new si();
	s.dis();

	

		
	}

}
