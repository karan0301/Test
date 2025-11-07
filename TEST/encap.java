package TEST;

class vehicle1
{
	private int chasisnumber;
	private String modelno;
	
	public void setchasis(int chasisnumber)
	{
		this.chasisnumber = chasisnumber;
	}
	
	public void setmodel(String modelno)
	{
		this.modelno = modelno;
	}
	
	public int getchasis()
	{
		return chasisnumber;
	}
	
	public String getmodel()
	{
		return modelno;
	}
}

public class encap 
{
	public static void main(String[] args)
	{
		vehicle1 V1 = new vehicle1();
		
		V1.setchasis(20015);
		V1.setmodel("New");
		
		System.out.println("the chasis number is: " + V1.getchasis());
		System.out.println("the model is: " + V1.getmodel());
	}
}
