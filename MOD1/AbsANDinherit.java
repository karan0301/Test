package MOD1;

abstract class vehicle
{
	abstract void num();
}

class elevehicle extends vehicle
{	
	@Override
	void num()
	{
		System.out.println("The number is 21");
	}
}
public class AbsANDinherit 
{
	public static void main(String[] args)
	{
		elevehicle v1 = new elevehicle();
		
		v1.num();
	}
}
