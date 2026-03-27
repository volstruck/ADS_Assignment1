import java.util.Scanner;

public class Assignment1 {
    public static int SquareSum(int n) {
        if (n == 1) {
            return 1;
        }
        return n * n + SquareSum(n-1);
    }

    public static int Elements(int[] arr, int n){
        if (n <= 0){
            return 0;
        }

        return arr[n-1] + Elements(arr, n-1);
    }


    public static int Power(int b, int n) {
        if (n == 0) {
            return 1;
        }
        return b * Power(b, n - 1);
    }

    public static int BasePowerSum(int b, int n) {
        if (n == 0) {
            return 1;
        }
        return Power(b, n) + BasePowerSum(b, n - 1);
    }


    public static void PrintReverse(int n, Scanner sc) {
        if (n == 0) {
            return;
        }

        int x = sc.nextInt();
        PrintReverse(n - 1, sc);
        System.out.print(x + " ");
    }
}
