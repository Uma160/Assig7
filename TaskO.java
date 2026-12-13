import java.util.Scanner;
import java.util.Arrays;

public class TaskO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[][] arr = new long[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = sc.nextLong();
            arr[i][1] = i + 1;
        }

        Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));

        long minDistance = Long.MAX_VALUE;
        long index1 = 0;
        long index2 = 0;

        for (int i = 1; i < n; i++) {
            long distance = arr[i][0] - arr[i - 1][0];

            if (distance < minDistance) {
                minDistance = distance;
                index1 = arr[i - 1][1];
                index2 = arr[i][1];
            }
        }

        System.out.println(minDistance);
        System.out.println(index1 + " " + index2);
    }
}