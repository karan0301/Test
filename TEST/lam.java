//4.	Define a functional interface Calculator with a method int compute(int a, int b).
// Use a lambda expression to provide implementation for addition, subtraction, and multiplication.
package TEST;

interface Calculator
{
	int compute(int a, int b);
}

public class lam 
{
	public static void main(String[] args)
	{
		Calculator add = (a,b) -> a + b;
		Calculator sub = (a,b)-> a-b;
		
		int a=2,b=3;
		
		System.out.println("the addition is" +add.compute(a, b) );
	}
		
}
