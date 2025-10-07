package recapTask4;

ZADACHA  4
import java.util.ArrayDeque;
import java.util.Scanner;

public class BrowserHistoryNavigator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayDeque<String> backStack = new ArrayDeque<>();
        ArrayDeque<String> forwardStack = new ArrayDeque<>();
        String current = "home";  // Starting page

        System.out.println("Browser started at: " + current);

        while (true) {
            System.out.print("Command (visit <url> / back / forward / where / exit): ");
            String input = scanner.nextLine().trim();

            if (input.equals("exit")) {
                break;
            }

            // Handle "visit <url>"
            if (input.startsWith("visit ")) {
                String url = input.substring(6).trim();
                if (!url.isEmpty()) {
                    backStack.push(current);        // Save current page to backStack
                    current = url;                  // Go to new page
                    forwardStack.clear();           // Clear forward history
                    System.out.println("Visited: " + current);
                } else {
                    System.out.println("Invalid URL.");
                }
            }

            // Handle "back"
            else if (input.equals("back")) {
                if (!backStack.isEmpty()) {
                    forwardStack.push(current);     // Save current to forwardStack
                    current = backStack.pop();      // Go back
                    System.out.println("Went back to: " + current);
                } else {
                    System.out.println("No pages in back history.");
                }
            }

            // Handle "forward"
            else if (input.equals("forward")) {
                if (!forwardStack.isEmpty()) {
                    backStack.push(current);        // Save current to backStack
                    current = forwardStack.pop();   // Go forward
                    System.out.println("Went forward to: " + current);
                } else {
                    System.out.println("No pages in forward history.");
                }
            }

            // Handle "where"
            else if (input.equals("where")) {
                System.out.println("You are currently at: " + current);
            }

            // Handle unknown commands
            else {
                System.out.println("Unknown command. Please try again.");
            }
        }

        scanner.close();
        System.out.println("Browser closed.");
    }
}
