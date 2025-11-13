package Test_rupal.Java_practice;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class javaStreams {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Frank");

        // 1. Filter: Get names starting with 'C'
        List<String> filteredNames = names.stream()
                .filter(name -> name.startsWith("C"))
                .collect(Collectors.toList());
        System.out.println("Filtered names (starting with 'C'): " + filteredNames); // Output: [Charlie]

        // 2. Map: Transform names to uppercase
        List<String> upperCaseNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase names: " + upperCaseNames); // Output: [ALICE, BOB, CHARLIE, DAVID, EVE, FRANK]

        // 3. Sorted: Sort names alphabetically
        List<String> sortedNames = names.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted names: " + sortedNames); // Output: [Alice, Bob, Charlie, David, Eve, Frank]

        // 4. ForEach: Print each name
        System.out.print("Names using forEach: ");
        names.stream().forEach(name -> System.out.print(name + " ")); // Output: Alice Bob Charlie David Eve Frank

        // 5. Count: Count names with length greater than 4
        long count = names.stream()
                .filter(name -> name.length() > 4)
                .count();
        System.out.println("\nNames with length > 4: " + count); // Output: 3 (Alice, Charlie, David)

        // 6. Reduce: Concatenate all names with a comma
        String concatenatedNames = names.stream()
                .reduce("", (accumulator, name) -> accumulator + (accumulator.isEmpty() ? "" : ", ") + name);
        System.out.println("Concatenated names: " + concatenatedNames); // Output: Alice, Bob, Charlie, David, Eve, Frank
    }
}

