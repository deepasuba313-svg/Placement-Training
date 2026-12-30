class daddy{
	int money=2000;
	void showmoney()
	{
		System.out.println("Dad has Rs: "+money);
	}
}

class son extends daddy{
	void usemoney()
	{
		System.out.println("Son is using the parent money");
	}
	
}
public class single {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		son s=new son();
		s.showmoney();
		s.usemoney();
	}

}
