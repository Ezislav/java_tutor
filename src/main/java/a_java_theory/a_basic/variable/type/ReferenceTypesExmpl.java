package a_java_theory.a_basic.variable.type;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReferenceTypesExmpl {

    public static void main(String[] args) {

        // 1. String (строка — объект)
        String text = "Hello, Java";

        // 2. Массив (ссылочный тип)
        int[] numbers = {1, 2, 3, 4, 5};

        // 3. Wrapper-классы (объектные аналоги примитивов)
        Integer integerObject = 100;
        Double doubleObject = 3.14;
        Boolean booleanObject = true;

        // 4. Коллекции (работают только с объектами)
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Go");
        list.add("Python");

        // 5. Объект собственного класса
        Person person = new Person("Alex", 30);

        // 6. null — допустимое значение для ссылочных типов
        String emptyString = null;
        String x = emptyString;

        // Можно получить null pointer exception
        Integer y = null;
        int a = y;
        System.out.println("Our value are: " + a);

        // Вывод значений
        System.out.println("String: " + text);
        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Integer object: " + integerObject);
        System.out.println("Double object: " + doubleObject);
        System.out.println("Boolean object: " + booleanObject);
        System.out.println("List: " + list);
        System.out.println("Person: " + person);
        System.out.println("Null value: " + emptyString);
    }
}

// Пользовательский класс (ссылочный тип)
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + ", age " + age;
    }
}
