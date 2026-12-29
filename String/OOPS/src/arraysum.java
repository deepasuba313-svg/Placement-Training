import java.util.*;

class arraysum
{
    static int calculateSum(int a[])
    {
        int sum = 0;

        for(int i = 0; i < a.length; i++)
        {
            sum = sum + a[i];
        }

        return sum;
    }

    public static void main(String[] args)
    {
        Scanner ip = new Scanner(System.in);

        int n = ip.nextInt();
        int a[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = ip.nextInt();
        }

        System.out.println(calculateSum(a));
    }
}