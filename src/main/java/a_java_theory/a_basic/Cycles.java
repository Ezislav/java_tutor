package a_java_theory.a_basic;

public class Cycles {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        // Самый дефолтный вариант for
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }

        // Удобен для чтения элементов.
        for (int val : arr) {
            System.out.println(val);
        }

        // Цикл while
        // Проверяет условие до выполнения тела цикла.
        int a = 1;
        while (a > 5) {
            System.out.println("a меньше 5");
            a++;
        }

        // Цикл do-while
        // Тело выполнится минимум один раз
        int b = 0;
        do {
            System.out.println(b);
            b++;
        } while (b < 3);

        // break
        // break — выход из цикла
        for (int x = 5; x < 10; x++) {
            if (x == 7) {
                break;
            }
        }

        // continue
        // continue - пропускаем итерацию цикла
        for (int x = 1; x < 10; x++) {
            if (x == 4) {
                continue;
            }
        }
    }
}
