import java.util.regex.*;
import java.util.*;
public class pangram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter a new sentence: ");
		String str=ip.nextLine();
		str=str.toLowerCase();
		boolean flag=true;
		for(char ch='a';ch<='z';ch++)
		{
			if(str.indexOf(ch)==-1)
			{
				flag=false;
				break;
			}
		}
		if(flag)
			System.out.println("Pangram");
		else
			System.out.println("Not pangram");
	}

}
