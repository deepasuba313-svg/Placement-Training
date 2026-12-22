import java.util.regex.*;
public class regex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello Java";
		if(s.matches("[A-Z][a-z]"))
		{
			System.out.println("Only Alphabets: ");
		}
		else
		{
			System.out.println("Not Only Alphabets: ");
		}
	}

}
