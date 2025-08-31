package Exceptionhandling;


class FirstThread implements Runnable
{
	public void run()
	{
		for(int i=1;i<=10;i++)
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

class SecondThread implements Runnable
{
	public void run()
	{
		for(int i=1;i<=10;i++)
		{
			
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("Second Class= "+i);
		}
	}
}



class ThirdThread implements Runnable
{
	public void run()
	{
		for(int i=1;i<=10;i++)
		{
			
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("Third Class= "+i);
		}
	}
}


public class Multi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FirstThread f1 = new FirstThread();
		SecondThread f2 = new SecondThread();
		ThirdThread f3 = new ThirdThread();
		
		Thread t1 = new Thread(f1);
		Thread t2 = new Thread(f2);
		Thread t3 = new Thread(f3);
		
		
		
		t3.start();
		t1.start();
		t2.start();
		
	}

}
