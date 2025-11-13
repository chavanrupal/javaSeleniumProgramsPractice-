package Test_rupal.Java_practice;

import java.util.Scanner;

public class Factorial {
    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num = sc.nextInt();
        System.out.print("Factorial of" + num + "is = " + fact(num));

    }

    static int fact(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * (fact(n - 1));
        }
    }

}
