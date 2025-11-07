package TEST;

class Vehicles
{
	String Name;
	private int id;
	
	void setid(int id)
	{
		this.id = id;
	}
	
	int getid()
	{
		return id;
	}
}

public class OOPPS 
{
	public static void main(String[] args)
	{
		Vehicles V1 = new Vehicles();
		
		V1.setid(21);
		System.out.println("the is is " + V1.getid());
		
	}
}
