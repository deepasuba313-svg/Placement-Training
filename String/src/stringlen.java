
public class stringlen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="vvbvbKannanhghgh";
		System.out.println(s.length());
		System.out.println(s.charAt(2));
		System.out.println(s.substring(0,4));
		System.out.println(s.indexOf("kannan"));
		
		String s1="C,Java,Python,Sql";
		String arr[]=s1.split(",");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		// string equality
		// == -> checks whether the reference are equal
		// equals -> checks whether the contents are same.
		
		
		String s2= new String("Java");
		String s3= new String("Java");
		
		System.out.println(s2==s3);
		System.out.println(s2.equals(s3));
		
		
	}

}
