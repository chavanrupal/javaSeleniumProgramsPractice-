package Test_rupal.Java_practice;

class Constructor
{
    int test_a, test_b;
    Constructor(int a, int b)
    {
        test_a = a;
        test_b = b;
    }
    public static void main (String args[])
    {
        Constructor test = new Constructor(12, 15);
        System.out.println(test.test_a+" "+test.test_b);
    }
}