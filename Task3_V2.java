import java.util.Scanner;

public class Task3_V2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Введіть N (>=1): ");
            int N = Integer.parseInt(sc.nextLine().trim());
            if (N < 1) {
                System.out.println("N має бути >= 1");
                return;
            }

            System.out.println("Прості числа у діапазоні [1, " + N + "]:");
            for (int k = 2; k <= N; k++) {
                boolean isPrime = true;
                // перевірка дільників від 2 до sqrt(k)
                for (int d = 2; d * d <= k; d++) {
                    if (k % d == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.print(k + " ");
                }
            }
            System.out.println();
        } catch (NumberFormatException ex) {
            System.out.println("Помилка вводу цілого числа: " + ex.getMessage());
        }
    }
}
