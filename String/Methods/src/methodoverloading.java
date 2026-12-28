
public class methodoverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(add(7,12));
		System.out.print(add(7,12,74));
	}
	static int add(int a,int b)
	{
		return a+b;
	}
	
	static int add(int a,int b,int c)
	{
		return a+b+c;
	}
}
