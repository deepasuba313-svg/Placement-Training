import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        String str = ip.nextLine();

        String digits = str.replaceAll("\\D", "");
        System.out.println(digits.length());
    }
}