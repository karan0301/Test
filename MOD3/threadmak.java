package MOD3;

class thread1 extends Thread
{	
	public void run() {
	for(int i=0 ; i<=4;i++)
	{
		System.out.println(i);
	}}
}

class thread2 extends Thread
{
	public void run() {
	for(int i = 0;i<=4;i++)
	{
		System.out.println("hello");
	}}
}

public class threadmak 
{
	public static void main(String[] args)
	{
		thread1 t1 = new thread1();
		thread2 t2 = new thread2();
		
		t1.start();
		t2.start();
	}
}
