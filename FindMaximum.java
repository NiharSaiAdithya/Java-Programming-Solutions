import java.util.Scanner;

public class FindMaximum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] values = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();

        int maximum = values[0];
        for (int value : values) {
            if (value > maximum) maximum = value;
        }

        System.out.println("Maximum = " + maximum);
        sc.close();
    }
}
