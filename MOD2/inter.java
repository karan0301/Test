package MOD2;

interface gps
{
	void location();
}

interface camera
{
	void pic();
}

class vehicle implements gps,camera
{
	@Override
	public void location()
	{

	}
	
	@Override
	public void pic()
	{
		
	}
}

public class inter {

}
