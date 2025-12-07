package lr3;

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Введено не целое число!");
            return;
        }

        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Размер массива должен быть положительным числом!");
            return;
        }

        if (size > 1000) {
            System.out.println("Размер массива очень большой (" + size + ")");
            System.out.print("Продолжить? (да/нет): ");
            String answer = scanner.next();
            if (!answer.equalsIgnoreCase("да")) {
                return;
            }
        }

        int[] array = new int[size];

        System.out.println("array-и, которые при делении на 5 дают остаток 2:");

        for (int i = 0; i < size; i++) {
            array[i] = 2 + 5 * i;
            System.out.println("array[" + i + "] = " + array[i] + " (проверка: " + array[i] + " % 5 = " + (array[i] % 5) + ")");
        }

        System.out.println("Размер массива: " + size);
        System.out.println("Первое число: " + array[0]);
        System.out.println("Последнее число: " + array[size - 1]);
    }
}