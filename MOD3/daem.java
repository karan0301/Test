package MOD3;

class thd extends Thread
{
	public void run()
	{
		if(isDaemon())
		{
			System.out.println("Daemon");
		}
		else
		{
			System.out.println("Thread");
		}
	}
}

public class daem 
{
	public static void main(String [] args) {
	thd T1 = new thd();
	thd T2 = new thd();
	
	T1.setDaemon(true);
	
	T1.start();
	T2.start();
	
	
	}
	
	
}
