package lr3;

import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class ex10 {
    public static void main(String[] args) {
        Random random = new Random();
        int size = 10;

        Integer[] numbers = new Integer[size];

        System.out.println("Array из " + size + " случайных чисел:");
        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextInt(100);
            System.out.print(numbers[i] + " ");
        }

        Arrays.sort(numbers, Collections.reverseOrder());

        System.out.println("\nсортировка по убыванию:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }
}