package Test_rupal.Java_practice;

public class Fibonacci {
    public static void main(String a[]) {
        int n1=0;
        int n2 = 1;
        int count = 10;
        for (int i=2 ; i<=10; i++)
        {
           int n3 = n1+n2;
           System.out.print(" "+n3);
           n1=n2;
           n2=n3;

        }

    }
}
