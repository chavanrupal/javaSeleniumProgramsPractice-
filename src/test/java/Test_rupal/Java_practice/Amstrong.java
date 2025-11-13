package Test_rupal.Java_practice;

import java.util.Scanner;

public class Amstrong {
    public static void main(String a[])
    {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check if it is an Armstrong number: ");
        int number = sc.nextInt();
        sc.close();

        int sum = 0;
        int temp = number;

        while (temp != 0) {
            int digit = temp % 10;
            sum += (digit * digit * digit);
            temp /= 10;
        }

        if (sum == number) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }
    }
}
