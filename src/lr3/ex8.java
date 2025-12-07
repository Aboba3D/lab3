package lr3;

public class ex8 {
    public static void main(String[] args) {
        char[] letters = new char[10];
        char current = 'A';
        int count = 0;

        while (count < 10) {
            if (current != 'A' && current != 'E' && current != 'I') {
                letters[count] = current;
                System.out.print(letters[count] + " ");
                count++;
            }
            current++;
        }

        System.out.println("\nArray из 10 букв:");
        for (char letter : letters) {
            System.out.print(letter + " ");
        }
    }
}