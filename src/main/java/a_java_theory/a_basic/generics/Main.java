package a_java_theory.a_basic.generics;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Main main = new Main();

        // Работает, но считается устаревшим стилем с Java 7.
        // Box<String> box1 = new Box<String>();

        // Компилятор понимает тип из левой части
        Box<String> box2 = new Box<>(); // diamond operator
        box2.setItem("test");
        Box.printAndReturn("some");
        AnotherBox<Integer, String> anotherBox = new AnotherBox<>(12, "some text");

        // Equals of different types
        List<Integer> list1 = new ArrayList<>();
        // List<Number> list2 = new ArrayList<>();
        List<? extends Number> list2 = new ArrayList<>(); // List<Integer> != List<Number>
        System.out.println(list1 == list2);               // Однинаковые типы, можем сравнивать

        // Unbounded <?>
        List<String> l1 = new ArrayList<>();
        l1.add("1");
        l1.add("2");
        main.unboudedEx(l1);

        // Upper bounded <? extends T>
//        List<? extends Number> l2 = new ArrayList<>();
//        l2.add()
    }

    // Unbounded <?>
    void unboudedEx(List<?> list) {

        for (Object o : list) {
            System.out.println(o);
        }

        // В самом методе ошибка при добавлении чего-нибудь, потому что тип неизвестен
        //  list.add("test");
        //  list.add(123);
    }

    // Upper bounded <? extends T>
    void upperBounded(List<? extends Number> list) {

        for (Object o : list) {
            System.out.println(o);
        }

        // Также не можем дообавить, так как не знаем какой путь будет
        // list.add(10);
    }

}

// Только тип T
class Box<T> {

    private T item;

    public T getItem() {
        return item;
    }

    public void setItem(T item) {
        this.item = item;
    }

    // Common T-type method
    public T method(T value) {
        System.out.println("do something");
        return value;
    }

    // Static T-type method
    public static <T> T printAndReturn(T value) {
        System.out.println("do something");
        return value;
    }

    // Another example
    public static <E> E test(E value) {
        return value;
    }
}

// У класса могут быть только тип T и тип V
class AnotherBox<T, V> {

    private T item1;
    private V item2;

    public AnotherBox(T item1, V item2) {
        this.item1 = item1;
        this.item2 = item2;
    }
}

// <? extends T>
/*
class NumberBox<? extends T> {

    private T num;

    public NumberBox(T num) {
        this.num = num;
    }

    public T getNum() {
        return num;
    }

    public void setNum(T num) {
        this.num = num;
    }
}
*/




