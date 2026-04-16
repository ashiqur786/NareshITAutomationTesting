package kotak.loans.carloans;

public class HDFC implements Rbi
{

	public static void main(String[] args) 
	{
		HDFC h=new HDFC();
		h.deposit();
		h.withdrawal();
	}

	@Override
	public void withdrawal() {
		
		System.out.println("iam withdrawaling money from HDFC");
		
	}


	@Override
	public void deposit() {
		
		System.out.println("iam depositing money in HDFC");
		
	}

}
