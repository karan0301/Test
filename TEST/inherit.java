package TEST;

class vehicle
{
	void start()
	{
		System.out.println("Vehicle is starting");
	}
}

class car extends vehicle
{
	@Override
	void start()
	{
		System.out.println("Car starts with key");
	}
}

class bike extends vehicle
{
	@Override
	void start()
	{
		System.out.println("Bike starts with kick");
	}
	
}

public class inherit 
{
	public static void main(String[] args)
	{
		vehicle V1 = new vehicle();
		vehicle V11 = new car();
		V1.start();
		V11.start();
	}
}
