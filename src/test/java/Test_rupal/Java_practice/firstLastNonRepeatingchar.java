package Test_rupal.Java_practice;

public class firstLastNonRepeatingchar {
    public static void main(String a[]) {
        String str = "swiss";
        char first = '\0';
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == c) {
                    count++;
                }
            }

            if (count == 1) {
                first = c;
                break; // stop after finding first unique char
            }
        }

        // Find last non-repeating character
        char last = '\0';
        for (int i = str.length() - 1; i >= 0; i--) {
            char c = str.charAt(i);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == c) {
                    count++;
                }
            }

            if (count == 1) {
                last = c;
                break; // stop after finding last unique char
            }
        }

        // Print results
        if (first != '\0') {
            System.out.println("First non-repeating character: " + first);
        } else {
            System.out.println("No first non-repeating character found.");
        }

        if (last != '\0') {
            System.out.println("Last non-repeating character: " + last);
        } else {
            System.out.println("No last non-repeating character found.");
        }
    }
}
