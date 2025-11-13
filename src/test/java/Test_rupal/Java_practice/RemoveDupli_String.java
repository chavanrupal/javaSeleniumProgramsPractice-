package Test_rupal.Java_practice;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDupli_String {
    public static void main(String[] a) {
        //to remove duplicate element in String
        String str = "testenter";
//        LinkedHashSet<Character> ls = new LinkedHashSet<Character>();
//        for (int i = 0; i < str.length(); i++) {
//            ls.add(str.charAt(i));
//        }
//        for (Character ch : ls) {
//            System.out.print(ch);
//        }
//

//        for (int i = 0; i < str.length() - 1; i++) {
//            char c = str.charAt(i);
//            for (int j = i + 1; j < str.length(); j++) {
//                if (c == str.charAt(j)) {
//                    System.out.println(c);
//
//
//                }
//
//
//            }
//            break;


// to remove duplicate element from array
        int[] a1 = {4, 3, 4, 5, 6, 2, 4};
        int size = a1.length;
        System.out.println(size);
        Set<Integer> arr = new LinkedHashSet<Integer>();
        for (int i1 = 0; i1 < size; i1++) arr.add(a1[i1]);
        Object[] arraywithoutduplicates = arr.toArray();
        for (int i2 = 0; i2 < arraywithoutduplicates.length; i2++) {
            System.out.println(arraywithoutduplicates[i2]);
        }

    }
}



