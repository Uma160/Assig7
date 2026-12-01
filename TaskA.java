import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int n = scanner.nextInt();

        List<Integer> numbers = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }


        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) < 0) {
                numbers.set(i, 0);
            }


            System.out.print(numbers.get(i) + " ");
        }


    }
}
