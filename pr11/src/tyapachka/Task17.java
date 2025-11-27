package tyapachka;

import java.util.Scanner;

public class Task17 {
    public static void main(String[] args) {
        System.out.println("Введите последовательность (0 для конца):");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Максимум: " + recursion(scanner));
    }

    public static int recursion(Scanner scanner) {
        int n = scanner.nextInt();
        if (n == 0) {
            return 0;
        }

        int maxInRest = recursion(scanner);
        return Math.max(n, maxInRest);
    }
}