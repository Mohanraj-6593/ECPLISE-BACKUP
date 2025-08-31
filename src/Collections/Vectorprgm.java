package Collections;
import java.util.Vector;

public class Vectorprgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Integer> list=new Vector<Integer>();
		
		list.add(100);
		list.add(105);
	    list.add(110);
		list.add(115);
		list.add(120);
	//	System.out.println(list);
		list.remove(1);
		for(int i: list)
		{
			System.out.println(i);
		}
		

	}

}
