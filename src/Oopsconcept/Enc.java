package Oopsconcept;


class E
{
private	int a=10;
	
	public int getA() {
	return a;
}

public void setA(int a) {
	this.a = a;
}

	public void play()
	{
		System.out.println("E Class");
	}
}





public class Enc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		E val = new E();
		
		val.setA(20);
		System.out.println(val.getA());
		val.play();
		
		
		
	}

}
