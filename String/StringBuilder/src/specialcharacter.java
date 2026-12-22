import java.util.regex.*;
public class specialcharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello@123#Java";
		String res=s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(res);
	}

}
