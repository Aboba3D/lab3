package lr3;

import java.util.Scanner;

public class ex4dowhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое целое число: ");
        int num1 = scanner.nextInt();

        System.out.print("Введите второе целое число: ");
        int num2 = scanner.nextInt();

        int start, end;

        if (num1 <= num2) {
            start = num1;
            end = num2;
        } else {
            start = num2;
            end = num1;
        }

        System.out.println("Все целые числа от " + start + " до " + end + ":");

        int i = start;
        if (start <= end) {
            do {
                System.out.print(i + " ");
                i++;
            } while (i <= end);
        }

        System.out.println();
    }
}