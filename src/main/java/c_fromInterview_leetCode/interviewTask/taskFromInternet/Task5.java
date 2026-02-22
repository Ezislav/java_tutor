package c_fromInterview_leetCode.interviewTask.taskFromInternet;

import java.util.Arrays;

public class Task5 {

//    Напишите функцию, которая принимает на вход массив чисел и возвращает новый массив c тем же количеством элементов,
//    где каждый элемент является произведением всех элементов исходного массива, кроме текущего.

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6};
        foo(array);
    }

    public static int[] foo(int[] sourceArray) {

        int[] newArray = new int[sourceArray.length];

        for (int i = 0; i < sourceArray.length; i++) {

            int currentSum = 1;

            for (int k = 0; k < sourceArray.length; k++) {
                currentSum *= sourceArray[k];
            }

            newArray[i] =  currentSum / sourceArray[i];
        }

        System.out.println(Arrays.toString(newArray));
        return newArray;
    }
}