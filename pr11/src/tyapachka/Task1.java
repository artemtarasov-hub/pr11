package tyapachka;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scanner.nextInt();
        recursion(1, 1, n);
    }

    public static void recursion(int currentNumber, int count, int totalLeft) {
        if (totalLeft == 0) {
            return;
        }

        System.out.print(currentNumber + " ");

        if (count > 1) {
            recursion(currentNumber, count - 1, totalLeft - 1);
        } else {
            recursion(currentNumber + 1, currentNumber + 1, totalLeft - 1);
        }
    }
}