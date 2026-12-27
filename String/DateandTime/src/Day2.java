
import java.util.*;

class Day2
{
    public static void main(String[] args)
    {
        Scanner ip = new Scanner(System.in);

        int n = ip.nextInt();
        int a[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = ip.nextInt();
        }


        // CODE 1: Find highest and lowest marks

        /*
        int max = a[0];
        int min = a[0];

        for(int i = 1; i < n; i++)
        {
            if(a[i] > max)
            {
                max = a[i];
            }

            if(a[i] < min)
            {
                min = a[i];
            }
        }

        System.out.println("Highest: " + max);
        System.out.println("Lowest: " + min);
        */


        // CODE 2: Calculate average marks

        /*
        int sum = 0;

        for(int i = 0; i < n; i++)
        {
            sum = sum + a[i];
        }

        double avg = (double)sum / n;

        System.out.println("Average: " + avg);
        */


        // CODE 3: Count students who scored above 50

        /*
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            if(a[i] > 50)
            {
                count++;
            }
        }

        System.out.println(count);
        */


        // CODE 4: Count students who failed (below 35)

        /*
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            if(a[i] < 35)
            {
                count++;
            }
        }

        System.out.println(count);
        */


        // CODE 5: Find second highest mark (distinct)

        /*
        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++)
        {
            if(a[i] > max)
            {
                second = max;
                max = a[i];
            }
            else if(a[i] > second && a[i] != max)
            {
                second = a[i];
            }
        }

        if(second == Integer.MIN_VALUE)
        {
            System.out.println("Second highest does not exist");
        }
        else
        {
            System.out.println("Second highest: " + second);
        }
        */


        // CODE 6: Sort marks in ascending order

        /*
        int temp;

        for(int i = 0; i < n - 1; i++)
        {
            for(int j = 0; j < n - i - 1; j++)
            {
                if(a[j] > a[j+1])
                {
                    temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }

        for(int i = 0; i < n; i++)
        {
            System.out.print(a[i] + " ");
        }
        */


        // CODE 7: Find percentage of marks above 75

        /*
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            if(a[i] > 75)
            {
                count++;
            }
        }

        double percentage = (double)count / n * 100;

        System.out.println("Percentage: " + percentage + "%");
        */


        // CODE 8: Find difference between highest and lowest marks

        int max = a[0];
        int min = a[0];

        for(int i = 1; i < n; i++)
        {
            if(a[i] > max)
            {
                max = a[i];
            }

            if(a[i] < min)
            {
                min = a[i];
            }
        }

        System.out.println("Difference: " + (max - min));

    }
}
