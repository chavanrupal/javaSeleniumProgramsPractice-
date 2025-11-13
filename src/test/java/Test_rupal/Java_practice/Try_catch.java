package Test_rupal.Java_practice;

public class Try_catch {
//    private String s1;
//    private String s2;
//    private String s3;

    public  static void main(String a[])
    {
        Try_catch obj = new Try_catch();
        obj.a1();
    }
    public int a1()
    {
       try{

           int i = 10/0;
           return 10;
           //           return s1 = "test";

       }
       catch(Exception e){
//           return s2 = "test2";
        return 20;
    }
       finally {
//           return s3 = "test3";
           return  30;
       }
    }
}

