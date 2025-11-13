package Test_rupal.Java_practice;

public class AscendingOrderArrayEle {
    public static void main(String a[])
    {
        int ar[] = {12,78,56,67,13,70,100};
        int temp = 0;
        System.out.println("Elements of array original: ");
        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i] + " ");
        }
        for(int i = 0; i < ar.length; i++)
        {
            for(int j = i+1; j<ar.length; j++)
            {
                if(ar[i]>ar[j])
                {
                    temp = ar[i];
                    ar[i] = ar[j];
                    ar[j] = temp;
                }
            }

        }
        System.out.println();
        System.out.println("Elements of array sorted in ascending order: ");
        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i] + " ");
        }
    }
}
