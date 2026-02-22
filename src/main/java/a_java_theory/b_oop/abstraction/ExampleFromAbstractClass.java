package a_java_theory.b_oop.abstraction;

public class ExampleFromAbstractClass extends AbstractСlass {

    ExampleFromAbstractClass() {
        super("Andrey", 27);
    }

    public static void main(String[] args) {
        ExampleFromAbstractClass example = new ExampleFromAbstractClass();
        example.sayHello();
    }

    // реализация абстрактного метода
    @Override
    void sayHello() {
        System.out.println("Say Hello from Child");
    }
}