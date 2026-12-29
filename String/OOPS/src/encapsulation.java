class Bankaccount{
	private double balance;
	public void deposit(double amount)
	{
		if(amount>0)
		{
			balance = balance+amount;
			System.out.println("Amount Deposit");
		}
		
		else
			System.out.println("Amount Invalid");
	}
	
	public void withdraw(double amount)
	{
		if(amount>0 &&balance>=amount)
		{
			balance = balance-amount;
			System.out.println("Amount withdrawed");
		}
		
		else
			System.out.println("Amount Invalid");
	}
	
	
	public double getbalance()
	{
		return balance;
	}
}
public class encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bankaccount b1=new Bankaccount();
		b1.deposit(5000);
		b1.withdraw(2000);
		System.out.println(b1.getbalance());
	}

}
