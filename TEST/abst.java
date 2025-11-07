package TEST;

abstract class Animal
{
	abstract void transport();
	public void mode()
	{
		System.out.println("Traveling");
	}
}

class Bird extends Animal
{
	@Override
	void transport()
	{
		System.out.println("FLYING");
	}
}


public class abst 
{
	public static void main(String[] args)
	{
		Animal A1 = new Bird();
		
		A1.transport();
		A1.mode();
		
	}
}
