package MOD2;


class InvalidAge extends Exception
{
	public InvalidAge(String message)
	{
		super(message);
	}
}

public class execp 
{
	static void chkage(int age) throws InvalidAge
	{
		if(age>18)
		{
			System.out.println("VALID");
		}
		else
		{
			throw new InvalidAge("AGE ERROR");
		}
	}
	
	public static void main(String[] args)
	{
		int age =18;
		
		try
		{
			chkage(age);
		}
		catch(InvalidAge a)
		{
			System.out.println("AGE ERROR");
		}
	}
}


