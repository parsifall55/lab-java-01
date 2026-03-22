import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Створюю одновимірний масив на 200 елементів
        int[] array = new int[200];

        // Створюю маску для перевірки, які елементи є додатними
        boolean[] mask = new boolean[200];

        // Об'єкт для генерації випадкових чисел
        Random random = new Random();

        System.out.println("Початковий масив:");

        // Заповнюю масив випадковими числами в діапазоні від -100 до 100
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(201) - 100;
            System.out.print(array[i] + " ");
        }

        // Створюю маску: якщо число більше 0, то записую true
        for (int i = 0; i < array.length; i++) {
            mask[i] = array[i] > 0;
        }

        System.out.println("\n\nДодатні числа після фільтрації за маскою:");

        // За допомогою маски виводжу тільки додатні числа
        for (int i = 0; i < array.length; i++) {
            if (mask[i]) {
                System.out.print(array[i] + " ");
            }
        }

        // Замінюю всі від'ємні значення на 0
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                array[i] = 0;
            }
        }

        System.out.println("\n\nМасив після заміни від'ємних значень на нулі:");

        int sum = 0;

        // Виводжу оновлений масив і одночасно обчислюю суму елементів
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
            sum += array[i];
        }

        // Обчислюю середнє значення отриманого масиву
        double average = (double) sum / array.length;

        System.out.println("\n\nСереднє значення отриманого масиву: " + average);
    }
}