import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(Assignment1.SquareSum(4)); // 30

        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Assignment1.Elements(arr, 3)); //6

        System.out.println(Assignment1.BasePowerSum(4,3)); //85

        int n = sc.nextInt(); //3
        Assignment1.PrintReverse(n, sc); //4 6 7 --> 7 6 4

    }
}
