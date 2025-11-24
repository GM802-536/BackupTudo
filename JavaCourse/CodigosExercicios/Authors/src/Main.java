import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String bookInfo = "Head First Design Patterns: Building Extensible and Maintainable Object-Oriented Software | Author: Eric Freeman";
        String title ="";
        List<String> authors = new ArrayList<String>();
        String description = "";

        title = bookInfo.substring(0,bookInfo.indexOf(":"));
        title = title.strip();
        System.out.println("Book title: " + title);

        description = bookInfo.substring(bookInfo.indexOf(":")+1, bookInfo.indexOf("|"));
        description = description.strip();
        System.out.println("Book description: " + description);

        String authorIdentifier = "Author:";
        int startIndex = bookInfo.indexOf(authorIdentifier) + authorIdentifier.length();

        while(bookInfo.contains("Author:")) {
            bookInfo = bookInfo.substring(startIndex);
            System.out.println("\n\nbookInfo: " + bookInfo);

            String author = "";
            if (bookInfo.contains(",")) {
                author = bookInfo.substring(0, bookInfo.indexOf(","));
            } else {
                author = bookInfo;
            }
            System.out.println("Author: " + author);
            authors.add(author.stripLeading());
            startIndex = bookInfo.indexOf(authorIdentifier) + authorIdentifier.length();
        }
        int i=1;
        for(String author : authors ) {
            if(i<authors.size())
                System.out.print(author +", ");
            else
                System.out.print(author + ".");
            i++;
        }
    }
}