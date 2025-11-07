package TEST;
import java.util.Scanner;
class InvalidAgeException extends Exception
{
	public InvalidAgeException(String message)
	{
		super(message);
	}
}

public class throww 
{
	static void checkage(int age) throws InvalidAgeException
	{
		if(age < 18)
		{
			throw new InvalidAgeException("age is less than 18");
		}
		else
		{
			System.out.println(age);
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the age");
		int age = sc.nextInt();
		
		try
		{
			checkage(age);
		}
		catch(InvalidAgeException a)
		{
			System.out.println("The age is less than 18");
		}
	}
}
