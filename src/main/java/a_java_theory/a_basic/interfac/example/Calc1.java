package a_java_theory.a_basic.interfac.example;

public interface Calc1 {

    // поля-константы
    public static final double PI = 3.14159265;

    public abstract long sum(int a, int b);

    // убираем повторяемость кода в реализации, засовываем реализацию в сам интерфейс
    // класс, который будет реализовывать интерефейс не обязан переопределять default метод
    // Если есть необходимость, то можем переопредилить его в классе
    public default int someMethod(int a, int b) {
        return 0;
    }

    // вызывать static методы можем только от имени интерфейса

    // 1. Отпадает необходимость писать различные хелперы, которые идут в комплекте с интерфейсом
    // 2. Писать реализации методов, которые нельзя переопределить или наследовать
    static double circleArea(int radius) {
        return PI * 2/4;

    }

    // private методы нужны для внутреннего устройства интерфейса, для вспомогательных методов, чтобы обобщать общий код
    // не наследуются, не переопределяются
    private static void doSomething() {
        System.out.println("do something");
    }

    private void doing() {
        System.out.println("doing");
    }


}
