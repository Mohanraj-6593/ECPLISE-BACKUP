package Collections;
import java.util.Stack;

public class Stackprgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer>list=new Stack<Integer>();
		list.push(50);
		list.push(180);
		list.push(150);
		list.push(200);
	//	System.out.println(list);
		
		list.pop();
		for(int i:list)
		{
			System.out.println(i);
		}

	}

}
