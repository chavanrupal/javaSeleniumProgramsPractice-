package Test_rupal.Java_practice;

import java.util.HashMap;
import java.util.Map;

public class occuranceEachCharinString {
    public static void countCharacterOccurrences(String str) {
        Map<Character, Integer> charCounts = new HashMap<>();
        for (char c : str.toCharArray()) {
            if (charCounts.containsKey(c)) {
                charCounts.put(c, charCounts.get(c) + 1);
            } else {
                charCounts.put(c, 1); }
        }
        System.out.println("Character occurrences in \"" + str + "\":");
        for (Map.Entry<Character, Integer> entry : charCounts.entrySet()) {
            System.out.println("'" + entry.getKey() + "': " + entry.getValue()); } }
public static void main(String a[]){
//    String myString = "hello world";
    String smallCaps = "abcdABCDbcbcBCBCDDDDAAaa";
    countCharacterOccurrences(smallCaps);
}
}
