import java.util.Locale;
import java.util.Scanner;

public class Task1_SwitchCalculator_V4 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Введіть перше число: ");
            double a = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));

            System.out.print("Введіть оператор (+, -, *, /): ");
            String opStr = sc.nextLine().trim();
            if (opStr.isEmpty()) {
                System.out.println("Помилка: оператор не введено.");
                return;
            }
            char op = opStr.charAt(0);

            System.out.print("Введіть друге число: ");
            double b = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));

            double result;
            switch (op) {
                case '+': result = a + b; break;
                case '-': result = a - b; break;
                case '*': result = a * b; break;
                case '/':
                    if (b == 0.0) {
                        System.out.println("Помилка: ділення на нуль!");
                        return;
                    }
                    result = a / b;
                    break;
                default:
                    System.out.println("Невідомий оператор: " + op);
                    return;
            }
            System.out.printf("Результат: %.6f%n", result);
        } catch (NumberFormatException ex) {
            System.out.println("Помилка вводу числа: " + ex.getMessage());
        }
    }
}
