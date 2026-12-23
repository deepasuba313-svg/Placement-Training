import java.util.*;
public class toggle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		String str= ip.nextLine();
		String res="";
		for(int i=0;i<str.length();i++)
		{
			char c=str.charAt(i);
			if(Character.isLowerCase(c))
				res+=Character.toUpperCase(c);
			else if(Character.isUpperCase(c))
				res+=Character.toLowerCase(c);
			else
				res+=c;			
		}
		System.out.println("Result : "+res);
	}

}
