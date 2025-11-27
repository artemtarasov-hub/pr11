package tyapachka;

import java.util.Scanner;

public class Task16 {
    static class Result {
        int max;
        int count;

        public Result(int max, int count) {
            this.max = max;
            this.count = count;
        }
    }

    public static void main(String[] args) {
        System.out.println("Введите последовательность (0 для конца):");
        Scanner scanner = new Scanner(System.in);
        Result res = recursion(scanner);
        System.out.println("Количество элементов, равных максимуму: " + res.count);
    }

    public static Result recursion(Scanner scanner) {
        int n = scanner.nextInt();

        if (n == 0) {
            return new Result(Integer.MIN_VALUE, 0);
        }

        Result res = recursion(scanner);

        if (n > res.max) {
            return new Result(n, 1);
        } else if (n == res.max) {
            res.count++;
            return res;
        } else {
            return res;
        }
    }
}