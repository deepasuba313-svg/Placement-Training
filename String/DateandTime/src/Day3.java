
import java.util.*;

class Day3
{
    public static void main(String[] args)
    {
        Scanner ip = new Scanner(System.in);

        int r = ip.nextInt();
        int c = ip.nextInt();

        int a[][] = new int[r][c];

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                a[i][j] = ip.nextInt();
            }
        }


        // CODE 1: Check whether a matrix is an identity matrix

        /*
        int flag = 1;

        if(r != c)
        {
            flag = 0;
        }
        else
        {
            for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    if(i == j && a[i][j] != 1)
                    {
                        flag = 0;
                    }
                    else if(i != j && a[i][j] != 0)
                    {
                        flag = 0;
                    }
                }
            }
        }

        if(flag == 1)
        {
            System.out.println("Identity Matrix");
        }
        else
        {
            System.out.println("Not an Identity Matrix");
        }
        */


        // CODE 2: Check whether a matrix is a diagonal matrix

        /*
        int flag = 1;

        if(r != c)
        {
            flag = 0;
        }
        else
        {
            for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    if(i != j && a[i][j] != 0)
                    {
                        flag = 0;
                    }
                }
            }
        }

        if(flag == 1)
        {
            System.out.println("Diagonal Matrix");
        }
        else
        {
            System.out.println("Not a Diagonal Matrix");
        }
        */


        // CODE 3: Find the sum of diagonal elements

        /*
        int sum = 0;

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                if(i == j)
                {
                    sum = sum + a[i][j];
                }
            }
        }

        System.out.println(sum);
        */


        // CODE 4: Find the sum of boundary elements

        /*
        int sum = 0;

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                if(i == 0 || j == 0 || i == r-1 || j == c-1)
                {
                    sum = sum + a[i][j];
                }
            }
        }

        System.out.println(sum);
        */


        // CODE 5: Interchange first and last rows

        /*
        for(int j = 0; j < c; j++)
        {
            int temp = a[0][j];
            a[0][j] = a[r-1][j];
            a[r-1][j] = temp;
        }

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        */


        // CODE 6: Interchange first and last columns

        /*
        for(int i = 0; i < r; i++)
        {
            int temp = a[i][0];
            a[i][0] = a[i][c-1];
            a[i][c-1] = temp;
        }

        for(int i = 0; i < r; i++)
        {
            for(int j = 0; j < c; j++)
            {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        */


        // CODE 7: Print upper triangular matrix

        /*
        if(r == c)
        {
            for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    if(i <= j)
                    {
                        System.out.print(a[i][j] + " ");
                    }
                    else
                    {
                        System.out.print("0 ");
                    }
                }
                System.out.println();
            }
        }
        else
        {
            System.out.println("Square matrix required");
        }
        */


        // CODE 8: Print lower triangular matrix

        if(r == c)
        {
            for(int i = 0; i < r; i++)
            {
                for(int j = 0; j < c; j++)
                {
                    if(i >= j)
                    {
                        System.out.print(a[i][j] + " ");
                    }
                    else
                    {
                        System.out.print("0 ");
                    }
                }
                System.out.println();
            }
        }
        else
        {
            System.out.println("Square matrix required");
        }

    }
}
