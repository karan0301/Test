package MOD3;

class counter 
{
	int count = 0;
	
	synchronized void increment() 
	{
		count++;
	}
			
}

public class synchronised extends Thread
{
	static counter c = new counter();
	
	
	public void run()
	{
		for(int i=0;i<=100;i++)
		{
			c.increment();
		}
	}
	
	
	public static void main(String[] args) throws Exception
	{
		synchronised s1 = new synchronised();
		synchronised s2 = new synchronised();
		
		s1.start();
		s2.start();
		
		s1.join();
		s2.join();
		
		System.out.println("Final count: " + c.count);
	}
}
