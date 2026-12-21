
import java.util.Scanner;

public class InterchangeRowsColumns {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);

        int[][] a = new int[2][2];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                a[i][j] = ip.nextInt();
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = i + 1; j < 2; j++) {
                int temp = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = temp;
            }
        }

        System.out.println("After Interchanging Rows and Columns:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
