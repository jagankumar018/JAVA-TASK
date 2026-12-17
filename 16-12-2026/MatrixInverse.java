import java.util.Scanner;

public class MatrixInverse {
    public static void main(String[] args) {

        int[][] A = new int[2][2];
        double[][] Ainverse = new double[2][2];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter elements for matrix");

        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                System.out.println("Enter element:");
                A[i][j] = sc.nextInt();
            }
        }

        int det = (A[0][0]*A[1][1]) -
                  (A[0][1]*A[1][0]);

        if(det == 0) {
            System.out.println("Inverse does not exist");
        }
        else {

            int temp = A[0][0];
            A[0][0] = A[1][1];
            A[1][1] = temp;

            A[0][1] = -A[0][1];
            A[1][0] = -A[1][0];

            for(int i=0; i<2; i++) {
                for(int j=0; j<2; j++) {
                    Ainverse[i][j] = (double)A[i][j]/det;
                }
            }

            System.out.println("Inverse Matrix:");

            for(int i=0; i<2; i++) {
                for(int j=0; j<2; j++) {
                    System.out.print(Ainverse[i][j] + " ");
                }
                System.out.println();
            }
        }

        sc.close();
    }
}