package Test_rupal.Java_practice;


    public class stringclassdemo {

        public static void main(String[] args) {
// TODO Auto-generated method stub

//String : it is one of the prebuilt class in java
/* 1.String literal
2.by creating object of string*/

//            String a = " javatraining";//string


//                    String input = "I Love Java."; // reverse words from string
//                    String[] words = input.split(" ");
//
//                    StringBuilder output = new StringBuilder();
//                    for (int i = words.length - 1; i >= 0; i--) {
//                        output.append(words[i]).append(" ");
//                    }
//
//                    System.out.println(output.toString().trim());
            //to reverse whole sentence
            String input = "I Love Java.";
            String[] words = input.split(" ");

            StringBuilder output = new StringBuilder();
            for (int i = words.length - 1; i >= 0; i--) {
                output.append(words[i]).append(" ");
            }

            System.out.println(output.toString().trim());
            String str = "Welcome";
            String str1 ="welcome";

//            char ch[] = a.toCharArray();
//            String rev = "";
//
//            for( int i=a.length()-1;i>=0;i--) {
//                rev = rev + a.charAt(i); // another way to reverse string in java
//            }
//                System.out.println(rev);

//            for( int i=ch.length-1;i>=0;i--) {
//                System.out.print(ch[i]); // method to reverse string in java
//            }



//            System.out.println(a.charAt(2));
//            System.out.println(a.indexOf("e"));
//            System.out.println(a.substring(3, 6));
//            System.out.println(a.substring(5));
//            System.out.println(a.concat("rahul teaches"));
////a.length()
//            System.out.println(a.trim());
//            a.toUpperCase();
//            a.toLowerCase();
////split
//            String arr[] = a.split("t");
//            System.out.println(arr[0]);
//            System.out.println(arr[1]);
//            System.out.println(a.replace("t", "s"));


        }

    }


