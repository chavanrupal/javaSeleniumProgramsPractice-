package Test_rupal.Java_practice;

import java.util.Scanner;

public class primeNumber {
    public  static  void main(String a[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no-");
        int n = sc.nextInt();
        if(n==0|| n==1)
        {
            System.out.println("Not a prime no");
        }else
        {
            for(int i = 2; i<=(n/2); i++)
            {
                if(n%i==0)
                {
                    System.out.println("Not a Prime no");
                }
                else
                {
                    System.out.println("Prime no");
                }
            }
        }
    }
}
