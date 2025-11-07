package MOD1;

class Animal
{
	void movement()
	{
		System.out.println("walk");
	}
}

class bird extends Animal
{
	@Override
	void movement()
	{
		System.out.println("flying");
	}
}
public class inherit 
{
	public static void main(String[] args)
	{
		Animal A1 = new Animal();
		Animal A2 = new bird();
		
		A1.movement();
		A2.movement();
	}
}
