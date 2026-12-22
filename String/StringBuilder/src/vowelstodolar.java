import java.util.Scanner;

public class vowelstodolar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		String str=ip.nextLine();
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o'  || ch=='u'|| ch=='A' || ch=='I' || ch=='O'|| ch=='U')
				System.out.print(ch);
			else
				System.out.print("#");
		}
		
		System.out.println();
		String res=str.replaceAll("[^aeiouAEIOU]", "\\#");
		System.out.println(res);
	}

}
