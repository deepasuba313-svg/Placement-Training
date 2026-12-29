class Students 
{
	private int rollno;
	private String name;
	public void setData(int r, String n)
	{
		rollno=r;
		name=n;
	}
	
	public void display()
	{
		System.out.println("Roll no : "+rollno);
		System.out.println("Name : "+name);
		
	}
}
public class SetData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s=new Students();
		s.setData(101, "Kannan");
		s.display();
	}

}
