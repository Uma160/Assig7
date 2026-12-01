import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class TaskD {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        // 1. Сандардын санын (n) окуу
        int n = scanner.nextInt();

        List<Double> numbers = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextDouble());
        }

        int count = 0;
        double sum = 0.0;


        for (int i = 0; i < numbers.size(); i++) {
            double num = numbers.get(i);
            if (num < 0) {
                count++;
                sum += num;
            }
        }


        System.out.printf(Locale.US, "%d %.2f\n", count, sum);

        scanner.close();
    }
}
