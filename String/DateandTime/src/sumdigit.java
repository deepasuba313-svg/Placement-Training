
import java.util.regex.*;

public class sumdigit {
    public static void main(String[] args) {

        String str = "abc12def23gh4";
        int sum = 0;

        Pattern p = Pattern.compile("[0-9]+");
        Matcher m = p.matcher(str);

        while (m.find()) {
            sum = sum + Integer.parseInt(m.group());
        }

        System.out.println("Sum = " + sum);
    }
}
