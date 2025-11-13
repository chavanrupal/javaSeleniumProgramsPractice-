package Test_rupal.Java_practice;

public class Staticvar_Inheritance {
    static int a = 10;
}

class subclass extends Staticvar_Inheritance {
    int a = 50;
}

class check {
    public static void main(String a[]) {
        subclass obj = new subclass();
        int a1 = obj.a; // static var does not get inherit in subclass
        System.out.println(a1);
    }
}