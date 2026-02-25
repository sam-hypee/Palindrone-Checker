import java.util.Scanner;
import java.util.Scanner;
import java.util.Stack;

class Palindrome_checker {

    public static void main(String[] args) {
         System.out.println("      Palindrome Checker App     ");

            System.out.println("Version: 1.0");
            System.out.println("Welcome to the Palindrome Checker Application!");
            System.out.println("---------------------------------");


        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = scanner.nextLine();

        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (char c : word.toCharArray()) {
            stack.push(c);
        }

        String reversed = "";

        // Pop characters to reverse
        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        if (word.equals(reversed)) {
            System.out.println("Palindrome using Stack");
        } else {
            System.out.println("Not Palindrome");
        }

        scanner.close();
    }

}

