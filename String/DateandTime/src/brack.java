public class brack {
    public static void main(String[] args) {
        String str = "(a+b) * [c-d]";

        str = str.replaceAll("[()\\[\\]{}]", "");

        System.out.println(str);
    }
}