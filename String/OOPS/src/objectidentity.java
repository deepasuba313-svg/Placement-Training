class student{
	int id;
	String name;
	
	
}
public class objectidentity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student s1= new student();
		student s2= new student();
		s1.id=101;
		s1.name="Deepa";
		
		s2.id=101;
		s2.name="Deepa";
		
		System.out.println(s1==s2);
	}

}
