import java.util.Scanner;

public class WhiteSpaces {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        String str = ip.nextLine();

        str = str.replaceAll("\\s", "");
        System.out.println(str);
    }
}