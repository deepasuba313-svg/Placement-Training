import java.util.*;
public class validateemailaddress {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter your Email address:");
		String email=ip.nextLine();
		if(email.matches("[a-z0-9]+@[a-z]+\\.[a-z]{2,}+"))
			System.out.println("Valid email address");
		else
			System.out.println("Invalid email address");
		ip.close();
	}

}
