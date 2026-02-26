import java.util.Scanner;

public class PalindromeCheckerApp {
    public static void main(String[] args){



                // Program starts

                // Hardcoded string
                String text = "radar";

                // Convert string to char array
                char[] characters = text.toCharArray();

                // Two-pointer approach
                int start = 0;
                int end = characters.length - 1;
                boolean isPalindrome = true;

                while (start < end) {

                    // Compare start & end characters
                    if (characters[start] != characters[end]) {
                        isPalindrome = false;
                        break;
                    }

                    start++;
                    end--;
                }

                // Display result
                if (isPalindrome) {
                    System.out.println("\"" + text + "\" is a palindrome.");
                } else {
                    System.out.println("\"" + text + "\" is not a palindrome.");
                }

                // Program exits
            }
        }




