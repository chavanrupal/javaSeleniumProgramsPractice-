package Test_rupal.Java_practice;
class MyThread implements Runnable
{

    public void run()
    {
        System.out.print(" bar:"+ java.lang.Thread.currentThread().getName());
    }
    public void run(String s)
    {
        System.out.println(" baz");
    }
}
public class Thread1
{


    public static void main (String [] args)
    {
        MyThread t = new MyThread();
            Thread t1 = new Thread(t, "Thread1");
            Thread t2 = new Thread(t, "Thread2");
            t1.start();
            t2.start();


            {
                System.out.println(" foo");
            }


    }
}
