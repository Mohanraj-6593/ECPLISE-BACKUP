package Multithreading;



class FirstThreads implements Runnable
{
	public void run()
	{
		for(int i=1;i<=8;i++)
		{
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("First Class: "+i);
		}
	}
}



class SecondThreads implements Runnable
{
	public void run()
	{
		for(int i=1;i<=8;i++)
		{
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.out.println("Second Class: "+i);
		}
	}
}





public class Runnableinterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirstThreads f1= new FirstThreads();
		SecondThreads f2= new SecondThreads();
		
		Thread t1=new Thread(f1);
		Thread t2=new Thread(f2);
		
		
		t1.start();
		t2.start();
		

	}

}
