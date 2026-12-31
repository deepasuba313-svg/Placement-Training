class person{
	String name;
	int age;
	person(String name,int age )
	{
		this.name=name;
		this.age=age;
//		constructor chaining 
//		With one object how we are accessing all 
//		with inheritance, only the methods and variables are being inherited, to operate constructor we need to use super();
	}
}

class Employees extends person{
	 int employeeId;
	 double salary;
	 Employees(String name,int age , int employeeId, double salary)
	 {
		 super(name, age);
		 this.employeeId=employeeId;
		 this.salary=salary;
		 System.out.println("Employee constructor is called");
	 }	
}

class Managers extends Employees{
	String dept;
	Managers(String name,int age , int employeeId, double salary,String dept)
	{
		super(name,age,employeeId,salary);
		this.dept=dept;
		 System.out.println("Manager constructor is called");
	}
	
	void display()
	{
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("EmployeeId : "+employeeId);
		System.out.println("Salary : "+salary);
		System.out.println("Department : "+dept);
		
	}
	
}
public class RealTimePerson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Managers m=new Managers("Kannan", 20, 101, 25000,"Maintenance");
		m.display();
	}

}
