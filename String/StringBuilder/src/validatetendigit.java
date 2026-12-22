import java.util.*;

public class validatetendigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ip=new Scanner(System.in);
		System.out.println("Enter your mobile number:");
		String mobile=ip.nextLine();
		if(mobile.matches("[0-9]{10}"))
			System.out.print("Exactly 10 number matches");
		else
			System.out.print("Exactly 10 number not matches");
				
	}

}
