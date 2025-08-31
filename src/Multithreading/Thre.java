package Multithreading;

import Multithreading.FirstThread;
import Multithreading.SecondThread;

class FirstThread extends Thread
{
	public void run()
	{
		for(int i=1;i<=15;i++)
		{
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			System.out.println("First Class= "+i);
		}
	}
}

class SecondThread extends Thread
{
	public void run()
	{
		for(int i=1;i<=15;i++)
		{
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("Second Class= "+i);
		}
	}
}

class ThirdThread extends Thread
{
	public void run()
	{
		for(int i=1;i<=15;i++)
		{
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("Third Class= "+i);
		}
	}
}



public class Thre {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FirstThread f1 = new FirstThread();
		SecondThread f2 = new SecondThread();
		ThirdThread f3 = new ThirdThread();
		f3.start();
		f1.start();
		f2.start();
		
	}

}
