class Setter
{
	private int age;
	
	public void setAge(int age)
	{
		this.age=age;
	}
	
	public int getAge()
	{
		return age;
	}
}
public class getterandsetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Setter s=new Setter();
		s.setAge(22);
		System.out.println(s.getAge());
	}

}
