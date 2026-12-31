class calculator
{
	int add(int a,int b)
	{
	return a+b;
	}
	
	int add(int a,int b,int c)
	{
		return a+b+c;
	}
	double add(double a,double b,double c)
	{
		return a+b+c;
	}
	
}
public class compiletimepolymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		calculator c=new calculator();
		System.out.println(c.add(4, 5));
		
	
	}
}
