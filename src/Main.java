import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[][] array = new int[3][3];
        Random random = new Random();

        System.out.println("Початковий масив:");

        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        int minRow = 0;
        int minCol = 0;
        int maxRow = 0;
        int maxCol = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = random.nextInt(100) + 1;
                System.out.print(array[i][j] + "\t");

                sum += array[i][j];

                if (array[i][j] < min) {
                    min = array[i][j];
                    minRow = i;
                    minCol = j;
                }

                if (array[i][j] > max) {
                    max = array[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
            System.out.println();
        }

        System.out.println("\nСума всіх елементів: " + sum);
        System.out.println("Мінімальний елемент: " + min + " Індекси: [" + minRow + "][" + minCol + "]");
        System.out.println("Максимальний елемент: " + max + " Індекси: [" + maxRow + "][" + maxCol + "]");

        for (int i = 0; i < array.length; i++) {
            Arrays.sort(array[i]);
        }

        System.out.println("\nМасив після сортування кожного рядка:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
    }
}