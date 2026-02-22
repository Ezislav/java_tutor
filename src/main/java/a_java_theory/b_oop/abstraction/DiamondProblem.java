package a_java_theory.b_oop.abstraction;

public class DiamondProblem implements Fly, Run {
    // Ромбическая проблема (diamond problem):

    // у Fly есть execute()
    // у Run есть execute()
    // оба — default, компилятор не знает, какой выбрать

    // Java запрещает автоматический выбор и заставляет разработчика явно указать решение.

    // InterfaceName.super.method() — специальный синтаксис Java для вызова default метода у интерфейса
    // super здесь — НЕ объект это не вызов конструктора и не экземпляр интерфейса
    @Override
    public void execute() {
        Fly.super.execute();
        Run.super.execute();
    }

    @Override
    public void printInfo() {
        System.out.println("print some info");
    }
}

interface Fly {

    default void execute() {
        System.out.println("fly");
    }

    void printInfo();
}

interface Run {

    default void execute() {
        System.out.println("run");
    }

    void printInfo();
}