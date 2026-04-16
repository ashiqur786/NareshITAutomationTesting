package kotak.loans.carloans;

public interface Rbi 
{
	int x=10;
	public void withdrawal();
	public void deposit();
	
	public static void main(String[] args) 
	{
		//Rbi i=new Rbi();
		Rbi i;
		i =new HDFC();
		i.withdrawal();
		i.deposit();
		i= new ICICI();
		i.withdrawal();
		i.deposit();
		
		
	}
}