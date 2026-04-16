package kotak.loans.carloans;

public class ICICI implements Rbi
{

	public static void main(String[] args) 
	{
		ICICI i=new ICICI();
		i.deposit();
		i.withdrawal();

	}

	@Override
	public void withdrawal() {
		System.out.println("iam withdrawaling money from ICICI");
		
	}

	@Override
	public void deposit() {
		System.out.println("iam depositing money in ICICI ");
		
	}

}
