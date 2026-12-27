
import java.util.*;

class Main
{
    public static void main(String[] args)
    {
        Scanner ip = new Scanner(System.in);

        int n = ip.nextInt();
        String a[] = new String[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = ip.next();
        }

        // CODE 1: Count strings starting with vowels

        /*
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            char ch = Character.toLowerCase(a[i].charAt(0));

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            {
                count++;
            }
        }

        System.out.println(count);
        */


        // CODE 2: Count strings ending with a particular character

        /*
        char ch = ip.next().charAt(0);
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            if(a[i].charAt(a[i].length()-1) == ch)
            {
                count++;
            }
        }

        System.out.println(count);
        */


        // CODE 3: Find longest and shortest string

        /*
        String max = a[0];
        String min = a[0];

        for(int i = 1; i < n; i++)
        {
            if(a[i].length() > max.length())
            {
                max = a[i];
            }

            if(a[i].length() < min.length())
            {
                min = a[i];
            }
        }

        System.out.println("Longest: " + max);
        System.out.println("Shortest: " + min);
        */


        // CODE 4: Count strings having more than 5 characters

        /*
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            if(a[i].length() > 5)
            {
                count++;
            }
        }

        System.out.println(count);
        */


        // CODE 5: Find duplicate strings

        /*
        int found = 0;

        for(int i = 0; i < n; i++)
        {
            for(int j = i + 1; j < n; j++)
            {
                if(a[i].equals(a[j]))
                {
                    System.out.println(a[i]);
                    found = 1;
                    break;
                }
            }
        }

        if(found == 0)
        {
            System.out.println("No duplicates");
        }
        */


        // CODE 6: Search for a particular string

        /*
        String search = ip.next();
        int found = 0;

        for(int i = 0; i < n; i++)
        {
            if(a[i].equals(search))
            {
                found = 1;
                break;
            }
        }

        if(found == 1)
        {
            System.out.println("Found");
        }
        else
        {
            System.out.println("Not Found");
        }
        */


        // CODE 7: Convert all strings into uppercase

        /*
        for(int i = 0; i < n; i++)
        {
            a[i] = a[i].toUpperCase();
            System.out.println(a[i]);
        }
        */


        // CODE 8: Sort strings alphabetically

        /*
        String temp;

        for(int i = 0; i < n - 1; i++)
        {
            for(int j = 0; j < n - i - 1; j++)
            {
                if(a[j].compareTo(a[j+1]) > 0)
                {
                    temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }

        for(int i = 0; i < n; i++)
        {
            System.out.println(a[i]);
        }
        */


        // CODE 9: Count palindrome strings

        /*
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            String rev = "";

            for(int j = a[i].length()-1; j >= 0; j--)
            {
                rev = rev + a[i].charAt(j);
            }

            if(a[i].equals(rev))
            {
                count++;
            }
        }

        System.out.println(count);
        */


        // CODE 10: Find frequency of each string

        int visited[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            if(visited[i] == 1)
            {
                continue;
            }

            int count = 1;

            for(int j = i + 1; j < n; j++)
            {
                if(a[i].equals(a[j]))
                {
                    count++;
                    visited[j] = 1;
                }
            }

            System.out.println(a[i] + " = " + count);
        }

    }
}
