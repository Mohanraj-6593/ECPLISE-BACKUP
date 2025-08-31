package Collections;

import java.util.ArrayList;

public class arraylistprg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		
		list1.add(45);
		list1.add(56);
		list1.add(67);
//		list1.add(null);
		list1.add(45);
		
		
		System.out.println(list1);
		
//		list1.remove(1);
		System.out.println(list1);
//		list1.remove(1);
		

		System.out.println(list1);
		
		for(int i:list1 )
		{
			System.out.println(i);
		}
		
		
	}

}
