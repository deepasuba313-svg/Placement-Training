import java.util.*;
public class anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="listen";
		String s2="silent";
		char ch[]=s1.toCharArray();
		char ch2[]=s2.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
			System.out.print(ch[i]);
		}
		System.out.println();
	Arrays.sort(ch);
	Arrays.sort(ch2);
	
	if(Arrays.equals(ch,ch2))
		System.out.println("Yes its an anagram");
	else
		System.out.println("No its not an anagram");
	
	}

}
