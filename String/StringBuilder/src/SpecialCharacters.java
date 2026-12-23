import java.util.Scanner;

public class SpecialCharacters {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        String str = ip.nextLine();

        String special = str.replaceAll("[a-zA-Z0-9\\s]", "");
        System.out.println(special.length());
    }
}