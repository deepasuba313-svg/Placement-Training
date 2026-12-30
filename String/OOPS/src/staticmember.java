class student3{
	int rollno;//non static variable
	String name;
	static String college="Kite";
	
	student3(int rollno, String name)
	{
		this.rollno=rollno;
		this.name=name;
	}
	
	 void display()
	{
		System.out.println(rollno);
		System.out.println(name);
		System.out.println(college);
	}
	 
	 static void print()
	 {
		 System.out.println(college);
	 }
}
public class staticmember {

	public static void main(String args[])
	{
		student3 s= new student3(10,"Arun");
		student3 s1= new student3(20,"Kannan");
		student3 s2= new student3(30,"Deepa");
		s.display();
		s1.display();
		s2.display();
		student3.print();
	}
}
