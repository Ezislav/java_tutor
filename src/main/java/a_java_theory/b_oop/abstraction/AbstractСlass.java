package a_java_theory.b_oop.abstraction;

public abstract class AbstractСlass {

    private final String name;
    private final int age;

    AbstractСlass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // абстрактный метод (нет тела)
    abstract void sayHello();

    // обычный метод (есть тело)
    void printInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        // AbstractionWithClass abstractionWithClass = new AbstractionWithClass(); // ❌ нельзя
    }

}