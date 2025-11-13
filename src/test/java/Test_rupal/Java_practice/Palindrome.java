package Test_rupal.Java_practice;

import java.util.Scanner;

public class Palindrome {
    public static void  main(String a[]) {
        String reverse = "";
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number/String: ");
        String ar = sc.nextLine();
        for (int i = ar.length()-1; i>=0; i--)
        {
            reverse = reverse + ar.charAt(i);
        }
        if(ar.equals(reverse)) {
            System.out.println("Entered string/number is a palindrome.");
        }
        else
        {
            System.out.println("Entered string/number isn't a palindrome.");
        }
    }
}
