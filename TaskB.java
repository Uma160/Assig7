import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class TaskB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        List<String> words = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            words.add(scanner.next());
        }

        int count = 0;


        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);


            if (!word.isEmpty() && word.charAt(0) == 'A') {
                count++;
            }
        }

        System.out.println(count);

        scanner.close();
    }
}
