package a_java_theory.a_basic.this_and_super;

public class ThisExapmple {

    public static void main(String[] args) {

        // ===========================================
        User4 user4 = new User4();
        Service4 service4 = new Service4();
        // service4.process();
        user4.doSomething();
    }
}

// 1. Разрешение конфликта имён (поля vs параметры)
// Чаще всего используется в конструкторах и сеттерах:

class User1 {
    private String name;

    public User1(String name) {
        this.name = name;
    }

    /*
    Без this:
    name = name; // бессмысленно — параметр присваивается сам себе
    */
}

// 2. Вызов методов текущего объекта
class Demo {
    void a() {
        this.b();
    }

    void b() {
        System.out.println("Hello");
    }

    /*
    На практике this здесь необязателен:
        b();
    Но иногда используется для явной читаемости:
        this.b();
    */
}

// 3. Вызов конструктора текущего класса — this()
// Позволяет вызывать один конструктор из другого.
class User {

    private String name;
    private int age;

    public User(String name) {
        this(name, 0);
    }

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /*
    this(...) должен быть первой строкой конструктора
    нельзя одновременно использовать this() и super()
    */
}

// 4. Передача текущего объекта как параметра
class Service4 {
    void process(User4 user4) {

    }
}

class User4 {

    int x = 10;

    void doSomething() {

        Service4 s4 = new Service4();
        //Передаем сюда текущий объект
        s4.process(this);
        System.out.println("Передаем сюда текущий объект");
        System.out.println(this.x);
    }
}


