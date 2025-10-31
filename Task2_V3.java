import java.util.Scanner;

public class Task2_V3 {

    static int gcdWhile(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);
        if (x == 0) return y;
        if (y == 0) return x;
        while (x != y) {
            if (x > y) x = x - y;
            else y = y - x;
        }
        return x; // або y — вони рівні
    }

    static int gcdDoWhile(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);
        if (x == 0) return y;
        if (y == 0) return x;
        do {
            if (x > y) x = x - y;
            else if (y > x) y = y - x;
        } while (x != y);
        return x;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Введіть перше ціле число: ");
            int a = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Введіть друге ціле число: ");
            int b = Integer.parseInt(sc.nextLine().trim());

            int g1 = gcdWhile(a, b);
            int g2 = gcdDoWhile(a, b);

            System.out.println("НСД (while): " + g1);
            System.out.println("НСД (do-while): " + g2);
        } catch (NumberFormatException ex) {
            System.out.println("Помилка вводу цілого числа: " + ex.getMessage());
        }
    }
}
