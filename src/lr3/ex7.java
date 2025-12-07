package lr3;

import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Сколбко букв нужно в массиве? ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Нужно положительное число!");
            return;
        }

        char[] letters = new char[size];
        char current = 'а';

        System.out.println("Массив с буквами через одну:");
        for (int i = 0; i < size; i++) {
            letters[i] = current;
            System.out.print(letters[i] + " ");
            current += 2;
        }

        System.out.println("\nОбратный порядокк:");
        for (int i = size - 1; i >= 0; i--) {
            System.out.print(letters[i] + " ");
        }
    }
}