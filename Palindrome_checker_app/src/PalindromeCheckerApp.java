import java.util.Scanner;

public class PalindromeCheckerApp {
    public static void main(String[] args){



                // Program starts

                // Hardcoded string
                String original = "level";
                String reversed = "";

                // Reverse string using for loop
                for (int i = original.length() - 1; i >= 0; i--) {
                    reversed = reversed + original.charAt(i);  // String concatenation
                }

                // Compare original and reversed using equals()
                if (original.equals(reversed)) {
                    System.out.println("\"" + original + "\" is a palindrome.");
                } else {
                    System.out.println("\"" + original + "\" is not a palindrome.");
                }

                // Program exits
            }
        }



