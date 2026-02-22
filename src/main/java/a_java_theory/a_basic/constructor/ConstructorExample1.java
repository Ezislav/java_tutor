package a_java_theory.a_basic.constructor;

public class ConstructorExample1 {

    ConstructorExample1() {

    }
}

// Несколько конструкторов (перегрузка)
// Можно иметь несколько конструкторов с разными параметрами
class TestPerson {

    private String name;
    private int age;

    // 1-ый конструктор
    TestPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 2-ой конструктор
    TestPerson(String name) {
        this.name = name;
    }

    // Создание объектов с разными конструкторами
    TestPerson t1 = new TestPerson("Vasya", 32);
    TestPerson t2 = new TestPerson("Andrey");
}

// Конструкторы и наследование
/*
При создании объекта:
    1) Сначала вызывается конструктор родителя
    2) Потом — текущего класса
*/

// Пример 1
class Parent1 {

    private String type;

    Parent1() {
        System.out.println("Parent1 constructor");
    }
}

class Child1 extends Parent1 {

    Child1() {
        System.out.println("Child1 constructor");
    }

    public static void main(String[] args) {
//        Даже если super() не написан, он подставляется компилятором автоматически.
        new Child1();
    }
}

// Пример 2
class Parent2 {

    Parent2(String type) {
        System.out.println("Parent2 " + type + " constructor");
    }

    //Если бы рядом был бы такой пустой конструктор, то super() не был бы обязательным
    //    Parent2() {
    //    }
}

class Child2 extends Parent2 {

    // Если при наследовании, родительский конструктор параметризирован, то в потомке должен быть инициализирован родительский (super)
    // Java должна гарантировать, что родитель уже готов, никакой код ребёнка не должен выполняться раньше
    Child2() {
        super("Gregory"); // должно быть первой строкой
        System.out.println("Child2 constructor");
    }

    public static void main(String[] args) {
        new Child2();
    }
}