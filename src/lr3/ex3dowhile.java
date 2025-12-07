package lr3;

import java.util.Scanner;

public class ex3dowhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество чисел Фибоначчи: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Количество должно быть положительным числом");
            return;
        }

        int first = 1, second = 1;
        int i = 1;

        System.out.println("Последовательность чисел Фибоначчи:");

        do {
            if (i == 1) {
                System.out.print(first);
            } else if (i == 2) {
                System.out.print(" " + second);
            } else {
                int next = first + second;
                System.out.print(" " + next);
                first = second;
                second = next;
            }
            i++;
        } while (i <= count);

        System.out.println();
    }
}