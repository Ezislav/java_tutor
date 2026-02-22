package a_java_theory.a_basic.this_and_super;

public class SuperExample {


    public static void main(String[] args) {

        // ===========================================
        Parent1 parent1 = new Parent1();
        Child1 child1 = new Child1();
        child1.print();

        // ===========================================
        Parent2 parent2 = new Parent2();
        Child2 child2 = new Child2();
        child2.show();

        // ===========================================
        Parent3 parent3 = new Parent3(5);
        Child3 child3 = new Child3();
        child3.show();
    }
}

// 1. Доступ к полям родителя
class Parent1 {

    int x = 10;
}

class Child1 extends Parent1 {

    int x = 20;

    void print() {
        System.out.println(x);       // 20
        System.out.println(super.x); // 10
    }
}

// 2. Вызов методов родителя
class Parent2 {

    void show() {
        System.out.println("Parent");
    }
}

class Child2 extends Parent2 {

    @Override
    void show() {
        // вызывается parent2.show()
        super.show();
        System.out.println("Child");
    }
}

// 3. Вызов конструктора родителя — super()
class Parent3 {

    /*
    Вот здесь x — это локальный параметр конструктора, он не является полем класса, после выхода из конструктора переменной x больше не существует.
    Parent3(int x) {
        System.out.println(x);
    }
    */

    protected int x;

    Parent3(int x) {
        System.out.println(x);
    }
}

class Child3 extends Parent3 {

    // super(...) должен быть первой строкой конструктора
    // если у родителя нет конструктора без параметров, super(...) нужно писать явно
    Child3() {
        super(10);
        this.x = 5;  // Перезаписали значение родителя, так как у child нет поля x -> идем получать к parent это поле
    }

    void show() {
        System.out.println(super.x);
        System.out.println(this.x);
    }
}

