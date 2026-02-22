package a_java_theory.b_oop.abstraction;

// интерфейс и так абстрактный, незачем ставить ему abstract
abstract public interface AbstractInterface {

// Все поля интерфейса - константы, а не состояние объекта.
    // public
    // static
    // final
    int MAX_SIZE = 100;

    void sayHello(int MAX_SIZE);

    // default в интерфейсах это костыль для legacy кода, был добавлен в java 8, очень не рекомендуется к использованию
    // интерфейсы не должны содержать никакой реализации
    default void doSomething(String name) {
        System.out.println("do Something" + name);
    }


    private void calculate(String name) {
        System.out.println("do Something" + name);
    }

    /*void calculate1(String name) {
        System.out.println("do Something" + name);
    }*/
}
