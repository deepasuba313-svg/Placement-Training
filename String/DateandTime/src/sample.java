import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.*;
public class sample
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
    Scanner ip=new Scanner(System.in);
    System.out.println("Enter number");
    int a=ip.nextInt();
    int digit=0;
    double b= Math.sqrt(a);
    int c= Integer.parseInt(b);
    while(a>0)
    {
        int num=a%10;
        digit+=num;
        a=a/10;
    }
    System.out.println(digit);
	}
}
