import java.util.Scanner;
public class TransposeMatrix {
    public static void main(String[] args) {
        Scanner ip = new Scanner(System.in);

        int[][] a = new int[2][2];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                a[i][j] = ip.nextInt();
            }
        }

        System.out.println("Transpose Matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(a[j][i] + " ");
            }
            System.out.println();
        }
    }
}
