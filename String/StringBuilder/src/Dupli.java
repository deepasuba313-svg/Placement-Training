import java.util.Scanner;

public class Dupli {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);
        String str = ip.nextLine();

        str = str.replaceAll("\\s+", " ").trim();
        System.out.println(str);
    }
}