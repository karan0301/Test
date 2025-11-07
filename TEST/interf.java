package TEST;

interface gps
{
	void location();
	
}

interface steer
{
	void direction();
}

class car1 implements gps,steer
{
	@Override
	
	public void location()
	{
		System.out.println("Location fetch");
	}
	
	@Override
	public void direction()
	{
		System.out.println("Get direction");
	}
}

public class interf 
{
	public static void main(String[] args)
	{
		car1 c1 = new car1();
		
		c1.direction();
		c1.location();
	}
}
