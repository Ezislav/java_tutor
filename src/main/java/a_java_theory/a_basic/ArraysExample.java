package a_java_theory.a_basic;

import java.util.Arrays;

public class ArraysExample {

//    Массив — это структура данных, которая:
    //   1) хранит несколько значений одного типа
    //   2) имеет фиксированный размер
    //   3) элементы располагаются в памяти подряд
    //   4) индекс начинается с 0

    // Передаётся по ссылке
    // Arrays — утилитарный класс, все методы static

    public static void main(String[] args) {

        // 1. Через литерал
        int[] arr1 = {1, 2, 3};

        // 2. Через new
        int[] arr2 = new int[3];

        // 3. new + значения
        int[] arr3 = new int[]{1, 2, 3};

        // Длина массива
        System.out.println("длина массива: " + arr2.length);

        System.out.println(arr1[0]); // 1
        arr1[1] = 99;
        System.out.println(arr1.toString());

        // Перебор массива Обычный for
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }

        // for-each, в for-each нельзя менять сам элемент массива, только копию значения.
        for (int value : arr1) {
            System.out.println(value);
        }

        //Arrays
        ArraysExample arraysExample = new ArraysExample();
        arraysExample.Arrays();
    }

    // Arrays - класс для работы с массивами
    private void Arrays() {

        // Arrays.toString()
        // Вывести массив в консоль
        int[] arr = {1, 2, 3};
        System.out.println(Arrays.toString(arr)); // [1, 2, 3]

        // Arrays.sort()
        int[] arr1 = {5, 4, 3, 2, 1};
        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1)); // arr = [1, 2, 3, 4, 5]

        // Arrays.binarySearch()
        //Бинарный поиск (массив должен быть отсортирован):
        int[] arr2 = {1, 3, 5, 7};
        int index = Arrays.binarySearch(arr, 5);
        System.out.println(index); // 2

        // Arrays.equals()
        // Сравнение массивов по содержимому:
        int[] a = {1, 2};
        int[] b = {1, 2};
        System.out.println(Arrays.equals(a, b)); // true
    }
}
