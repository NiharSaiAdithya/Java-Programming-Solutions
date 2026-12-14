import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String value = sc.nextLine();

        String normalized = value.replaceAll("\\s+", "").toLowerCase();
        int left = 0, right = normalized.length() - 1;
        boolean palindrome = true;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not a palindrome");
        sc.close();
    }
}
