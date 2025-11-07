package TEST;

public class tryy 
{
	public static void main(String[] args) 
	{
		String[] str = {"mango", "banana"};
		
		try
		{
			System.out.println("accessing the 3rd element" + str[3]);
		}
		catch(ArrayIndexOutOfBoundsException a)
		{
			System.out.println("out of bound" + a.getMessage());
		}
		finally
		{
			System.out.println("finally block executed");
		}
	}
}
