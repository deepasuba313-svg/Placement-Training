import java.util.regex.*;
public class regex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="123A";
		Pattern p= Pattern.compile("[3][A-Z]");
		Matcher m=p.matcher(s);//for comparing
		if(m.find())// checking whether the patter is present in the string
		{
			System.out.print("Found: "+m.group());
		}
		else
		{
			System.out.print("Not Found");
		}
	}

}
