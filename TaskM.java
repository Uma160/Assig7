import java.util.Scanner;
import java.util.Arrays;

public class TaskM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int[] result = new int[n];

        int left = 0;
        int right = n - 1;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                result[left++] = arr[i];
            } else {
                result[right--] = arr[i];
            }
        }

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}