import java.util.*;
public class passwordchecking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter your password address:");
		String password=ip.nextLine();
		if(password.matches("(?=.*[A-Z])[a-z0-9A-Z.!\\-@#$%^&*()]{8,}"))
			System.out.println("Valid password ");
		else
			System.out.println("Invalid password ");
		ip.close();
	}

}
