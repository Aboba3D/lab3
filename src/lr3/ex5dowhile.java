package lr3;

import java.util.Scanner;

public class ex5dowhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество чисел для проверки: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Количество должно быть положительным числом");
            return;
        }

        int sum = 0;
        int number = 1;
        int found = 0;

        System.out.println("Числа удовлетворяющие условиям:");

        do {
            if (number % 5 == 2 || number % 3 == 1) {
                System.out.print(number + " ");
                sum += number;
                found++;
            }
            number++;
        } while (found < count);

        System.out.println("\nСумма чисел: " + sum);
    }
}