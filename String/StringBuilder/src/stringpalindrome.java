import java.util.*;
public class stringpalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		String str=ip.nextLine();
		String rev="";
		for(int i=str.length()-1;i>=0;i--)
		{
			rev+=str.charAt(i);
		}
		
		if(rev.equals(str))
		{
			System.out.println("Palindorme");
		}
		
		else
			System.out.println("Not a Palindorme");
		
		ip.close();
	}

}
