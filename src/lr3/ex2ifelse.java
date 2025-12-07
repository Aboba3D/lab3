package lr3;

import java.util.Scanner;

public class ex2ifelse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите название дня недели: ");
        String dayName = scanner.nextLine().trim().toLowerCase();

        int dayNumber;

        if (dayName.equals("понедельник")) {
            dayNumber = 1;
        } else if (dayName.equals("вторник")) {
            dayNumber = 2;
        } else if (dayName.equals("среда")) {
            dayNumber = 3;
        } else if (dayName.equals("четверг")) {
            dayNumber = 4;
        } else if (dayName.equals("пятница")) {
            dayNumber = 5;
        } else if (dayName.equals("суббота")) {
            dayNumber = 6;
        } else if (dayName.equals("воскресенье")) {
            dayNumber = 7;
        } else {
            System.out.println("Такого дня нет");
            return;
        }

        System.out.println("Порядковый номер дня в неделе: " + dayNumber);
    }
}