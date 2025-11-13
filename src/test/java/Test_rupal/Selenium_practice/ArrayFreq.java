package Test_rupal.Selenium_practice;

public class ArrayFreq {
    public static void main(String a[]) {
        int ar[] = new int[]{1,2,3,2,3,5};
        int fr[] = new int[ar.length];
        int visited = -1;
        for(int i=0; i<ar.length; i++)
        {
            int count = 1;
            {
                for(int j=1+i; j<ar.length; j++)
                {
                    if(ar[i]==ar[j])
                    {
                        count++;
                        fr[j] = visited;

                    }
                }
                if(fr[i] != visited)
                    fr[i] = count;
            }
        }
        System.out.println("---------------------------------------");
        System.out.println(" Element | Frequency");
        System.out.println("---------------------------------------");
        for(int i = 0; i < fr.length; i++){
            if(fr[i] != visited)
                System.out.println("    " + ar[i] + "    |    " + fr[i]);
        }
        System.out.println("----------------------------------------");
    }
}
