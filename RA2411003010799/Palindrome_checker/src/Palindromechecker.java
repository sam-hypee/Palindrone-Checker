import java.util.Scanner;
import java.util.Scanner;
import java.util.Stack;

class Palindrome_checker {

    public static void main(String[] args) {
         System.out.println("      Palindrome Checker App     ");
        System.out.println("Version: 1.0");
        System.out.println("Character Array Based Check");
        System.out.println("---------------------------------");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = scanner.nextLine();

        // Convert String to char array
        char[] characters = word.toCharArray();

        // Two-pointer approach
        int start = 0;
        int end = characters.length - 1;

        boolean isPalindrome = true;

        while (start < end) {
            if (characters[start] != characters[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }

        scanner.close();
    }

}


