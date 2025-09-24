package Lab1.doc;

import java.util.Scanner;

/**
 * Головний клас програми для роботи з числами Фібоначчі.
 */
public class Main {

    /**
     * Обчислює n-те число Фібоначчі.
     *
     * @param n порядковий номер
     * @return значення числа Фібоначчі
     */
    public static long fib(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }

    /**
     * Запускає програму: виводить числа Фібоначчі і перевіряє суму.
     */
    public static void main(String[] args) {
        int n;

        if (args.length > 0) {
            n = Integer.parseInt(args[0]);
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter how many Fibonacci numbers you want to calculate: ");
            n = sc.nextInt();
            sc.close();
        }

        FibonacciNumber[] numbers = new FibonacciNumber[n];
        long sum = 0;

        for (int i = 1; i <= n; i++) {
            long value = fib(i);
            numbers[i - 1] = new FibonacciNumber(i, value);
            sum += value;
        }

        System.out.println("\nFirst " + n + " Fibonacci numbers:");
        for (FibonacciNumber num : numbers) {
            System.out.println(num);
        }

        long formula = fib(n + 2) - 1;

        System.out.println("\nCalculated sum: " + sum);
        System.out.println("Formula check: F(" + (n + 2) + ") - 1 = " + formula);

        if (sum == formula) {
            System.out.println("Verification: The sum matches the formula");
        } else {
            System.out.println("Verification: The sum does NOT match the formula");
        }
    }
}
