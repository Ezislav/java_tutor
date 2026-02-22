package a_java_theory.a_basic.lyambda;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Example {

    public static void main(String[] args) {

        // Анонимный класс
        /*
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("do something");
            }
        };
        */

        // Лямбда выражения
        // 1. Без параметров:
        Runnable r1 = () -> System.out.println("do something");
        r1.run();

        // 2. Один параметр:
        Function<Integer, Integer> r2 = x -> x * 2;
        System.out.println(r2.apply(10));  // 20

        // 3. Несколько параметров:
        BiFunction<Integer , Integer, Integer> r3 = (a, b) -> a + b;
        System.out.println(r3.apply(4, 5)); //9

        // 4. С блоком кода:
        BiFunction<Integer , Integer, Integer> r4 = (a, b) -> {
            int sum = a + b;
            return sum;
        };
        System.out.println(r4.apply(12, 15)); //27
    }
}