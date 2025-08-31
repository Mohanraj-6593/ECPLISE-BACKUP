package Collections;
import java.util.LinkedList;

public class linkedprgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> list = new LinkedList<String>();
		list.add("YAMAHA");
		list.add("TVS");
		list.add("ROYAL ENFIELD");
		list.add("BAJAJ");
		// System.out.println(list);
		list.remove(1);

		for(String i: list)
		{
			System.out.println(i);
		}
		
		
		
	}

}
