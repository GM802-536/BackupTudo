import java.util.Arrays;

public class UrlGenerator {

    private static String[] specialChars = {"!", ",", ":", "_", "-", "'", "$", "."};

    public static String generatePathVariable(String title) {
        // 1. Return null if title is null or empty string ("")
        if (title.isBlank()) return null;

        // 2. Convert to lower case
        title = title.toLowerCase();

        // 3. Trim any leading & trailing whitespace in title. Hint: Use trim()
        title = title.trim();

        // 4. Replace any special characters with empty string "". Hint: replace() and not replaceAll()
        for (String specialChar : specialChars) {
            title = title.replace(specialChar, "");
        }

        // 5. Replace " " with "-". Use a maximum of 7 words from title. Hint: Use split & join
        title = title.replace(" ", "-");

        String[] t=title.split("-");
        t= Arrays.copyOfRange(t, 0, Math.min(t.length, 7));

        title = String.join("-", t);


        return title;
    }


    public static void main(String[] args) {
        String title = "   Java In-Depth: Become a Complete Java Engineer!";
        String pathVariable = generatePathVariable(title);
        System.out.println(title);
        System.out.println(pathVariable);

        title = "Head First Design Patterns: Building Extensible and Maintainable Object-Oriented Software";//" Head First Jav'a ";
        pathVariable = generatePathVariable(title);
        System.out.println("\n" + title);
        System.out.println(pathVariable);

    }

}