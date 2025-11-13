package Test_rupal.Java_practice;

import java.util.HashMap;
import java.util.Map;

public class rupal
{
    public static void main(String[] args) {
        String s = "AbcAbc";
        Map<Character,Integer> map = new HashMap<Character,Integer>();
        char ch[] = s.toCharArray();
        for (char c:ch) {
            if(map.containsKey(c))
            {
                int count = map.get(c)+1;
               map.put(c,count);

        }    else
            {
                map.put(c,1);
            }
        }
        System.out.println(map);

    }
}
