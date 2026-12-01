import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        List<Integer> firstList = new ArrayList<>();
        List<Integer> secondList = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            firstList.add(scanner.nextInt());
        }


        for (int i = 0; i < m; i++) {
            secondList.add(scanner.nextInt());
        }


        firstList.addAll(secondList);

        for (int i = 0; i < firstList.size(); i++) {
            System.out.print(firstList.get(i) + " ");
        }

        scanner.close();
    }
}
