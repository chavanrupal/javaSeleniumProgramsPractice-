package Test_rupal.Java_practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

public class testJava {
    public static void main(String[] a)
    {

        int[] b = {20,10,10,10,30,10,50,60,40,10,20,60 };
        LinkedHashSet<Integer> s = new LinkedHashSet<Integer>();

        // adding elements to LinkedHashSet
        for (int i = 0; i < b.length; i++)
            s.add(b[i]);

        List<Integer> sortedList = new ArrayList<>(s);
        Collections.sort(sortedList);

        System.out.print(sortedList);
    }

//        String s= "abcdABCDbcbcBCBCDDDDAAaa";
//        Hashmap<Character, Integer> map = new Hashmap<>();
//


    }

