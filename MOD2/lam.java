package MOD2;

interface compute
{
	int add(int a , int b);
}

public class lam 
{
	public static void main(String[] args)
	{
		compute add = (a,b) -> a+b;
		
		System.out.println(add.add(2,3));
		
	}
}
