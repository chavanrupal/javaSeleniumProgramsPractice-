package Test_rupal.Java_practice;

import java.util.HashMap;
import java.util.Map;

public class ArrayEleFreq {
    public static void main(String a[]) {
        int arr[] = {10, 20, 20, 10, 10, 20, 5, 20};
        HashMap<Integer, Integer>  map = new HashMap<Integer, Integer>(); //this program to find out occurances of each element in array,
        for (int i : arr) {

            if (map.containsKey(i)) {
                map.put(i, map.get(i) + 1);
            } else {
                map.put(i, 1);
            }

        }
        for (Map.Entry entry : map.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());


        }


    }
}
