import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class TaskJ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String word = sc.next();

            if (word.length() >= 4) {
                words.add(word);
            }
        }

        Collections.sort(words);

        for (String word : words) {
            System.out.print(word + " ");
        }
    }
}