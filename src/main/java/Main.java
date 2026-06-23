import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Техническое задание Aston QA Engineer");
        System.out.println("Артем Андрианов");


        try (Scanner sc = new Scanner(System.in)) {
            System.out.println();
            System.out.println("task 1");
            System.out.println("Введите числа a и b");

            System.out.print("Ввод числа a: ");
            int a = sc.nextInt();

            System.out.print("Ввод числа b: ");
            int b = sc.nextInt();
            sc.nextLine();
            task1(a,b);
// ----------------------------------------------------------------------------------
            System.out.println();
            System.out.println("task 2");
            System.out.println("Введите числа 2 строки");


            System.out.print("Введите первую строку: ");
            String firstString = sc.nextLine();

            System.out.print("Введите вторую строку: ");
            String secondString = sc.nextLine();

            task2(firstString, secondString);
//-----------------------------------------------------------------------------------
            System.out.println();
            System.out.println("task 3");
            task3();
        }
    }

    private static void task1(int a, int b) {

        if (a > b) {
            System.out.printf("a > b (%d > %d)\n", a, b);
        } else if (a < b) {
            System.out.printf("a < b (%d < %d)\n", a, b);
        } else {
            System.out.printf("a = b (%d = %d)\n", a, b);
        }
        System.out.println();
        System.out.println("Результат выполнения всех операций:");
        System.out.println("1. Сложение (a+b): " + (a+b));
        System.out.println("2. Вычитание (a-b): " + (a-b));
        if (b != 0) {
            System.out.println("3. Деление (a/b): " + (a/b));
            System.out.println("4. Деление с остатком (a%b): " + (a%b));
        } else {
            System.out.println("3. Деление на ноль запрещено");
            System.out.println("4. Деление на ноль запрещено");

        }
        System.out.println("5. Умножение (a*b): " + (a*b));
    }

    private static void task2(String firstString, String secondString) {
        if (firstString.equals(secondString)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }

    private static void task3() {
        int[] array = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Исходный массив " + Arrays.toString(array));
        System.out.println("Вывод всех чётных чисел в массиве");
        for (int element : array) {
            if (element % 2 == 0) System.out.print(element + " ");
        }
    }
}