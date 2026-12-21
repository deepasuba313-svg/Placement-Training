
public class search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello";
		char c='H';
		boolean flag=false;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==c)
			{
				flag=true;
				break;
			}
		}
		if(flag)
			System.out.print("Character is found");
		else
			System.out.print("Character is not found");
	}

}
