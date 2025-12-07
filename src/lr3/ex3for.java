package lr3;

import java.util.Scanner;

public class ex3for {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество чисел Фибоначчи: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Количество должно быть положительным числом");
            return;
        }

        int first = 1, second = 1;

        System.out.println("Последовательность чисел Фибоначчи:");

        if (count >= 1) {
            System.out.print(first);
        }
        if (count >= 2) {
            System.out.print(" " + second);
        }

        for (int i = 3; i <= count; i++) {
            int next = first + second;
            System.out.print(" " + next);
            first = second;
            second = next;
        }

        System.out.println();
    }
}