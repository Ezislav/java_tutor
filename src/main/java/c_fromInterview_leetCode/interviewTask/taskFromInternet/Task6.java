package c_fromInterview_leetCode.interviewTask.taskFromInternet;

import java.util.Arrays;

public class Task6 {

//    Задача 1. Напишите функцию, которая принимает на вход массив объектов и возвращает массив имен всех объектов.

    public static void main(String[] args) {

        Object[] arrObjects = {new Person("Andrey"), new Person("Gleb"), new Person("Alexey")};
        returnNames(arrObjects);
    }

    public static String[] returnNames(Object[] arrObjects) {

        String[] newArray = new String[arrObjects.length];

        for (int i = 0; i < arrObjects.length; i++) {

            newArray[i] = ((Person) arrObjects[i]).getName();
        }

        System.out.println(Arrays.toString(newArray));
        return newArray;
    }
}

class Person {
    String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}