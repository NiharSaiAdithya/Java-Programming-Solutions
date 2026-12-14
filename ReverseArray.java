import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] values = {4, 8, 1, 6, 3};
        int left = 0, right = values.length - 1;

        while (left < right) {
            int temp = values[left];
            values[left] = values[right];
            values[right] = temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(values));
    }
}
