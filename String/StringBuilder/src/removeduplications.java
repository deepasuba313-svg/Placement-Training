import java.util.Scanner;

public class removeduplications {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		String str=ip.nextLine();
		String res="";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(res.indexOf(ch)==-1)
			{
				res+=ch;
			}
		}
		System.out.println(res);
	}

}
