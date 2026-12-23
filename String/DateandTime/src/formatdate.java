import java.time.*;
import java.time.format.DateTimeFormatter;


public class formatdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate date= LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MMM/YYYY");
		System.out.print(date.format(f));
	}

}
