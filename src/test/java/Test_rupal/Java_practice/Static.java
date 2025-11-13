package Test_rupal.Java_practice;

public class Static
{
    static int i = 10;
//    public Static ()
//    {
//        System.out.println(this.i);
//    }
    void print()
    {
        i++;
        System.out.println(i); //instance methods can access static variables
    }

    public static void main (String[] args)

    {
        Static t = new Static();
        t.print();
        Static t1 = new B();
        t1.print();

    }
}
class B extends Static{
    int j = i*2;

        void print()
        {
            System.out.println(j); //instance methods can access static variables
        }


}