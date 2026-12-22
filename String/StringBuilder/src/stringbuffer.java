
public class stringbuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//its a class used to modify the string.
		
		StringBuffer sb = new StringBuffer("Java");
		sb.append(" Progaramming");
		sb.insert(4, " Kannan");
		System.out.print(sb);
		//StringBuilder is a mutable class used to modify strings without creating new objects
		//StringBuffer is a mutable class used to modify strings.(modifies the object)
	}

}
