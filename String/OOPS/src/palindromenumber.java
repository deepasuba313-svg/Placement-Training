import java.util.*;

class Main
{
    static boolean isPalindrome(int n)
    {
        int temp = n;
        int rev = 0;

        while(n > 0)
        {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }

        return temp == rev;
    }

    public static void main(String[] args)
    {
        Scanner ip = new Scanner(System.in);

        int n = ip.nextInt();

        System.out.println(isPalindrome(n));
    }
}