import java.util.Scanner;

public class PalindromeCheckerApp {
    public static void main(String[] args){


                // Program starts

                // Hardcoded string
                String text = "madam";

                // Check if palindrome
                String reversed = new StringBuilder(text).reverse().toString();
                boolean isPalindrome = text.equals(reversed);

                // Print result
                if (isPalindrome) {
                    System.out.println("\"" + text + "\" is a palindrome.");
                } else {
                    System.out.println("\"" + text + "\" is not a palindrome.");
                }

                // Program exits
            }
        }



