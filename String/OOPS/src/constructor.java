class Student{
	int id;
	String name;
	
	Student(int i, String n)
	{
		id=i;
		name=n;
	}
	
	void display()
	{
		System.out.println(id);
		System.out.println(name);
	}
}
public class constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(102,"Thulasivel");
		s1.display();
	}

}
