package a_java_theory.a_basic.interfac.example;

public class Ulator implements Calc1, Calc2 {

    @Override
    public long sum(int a, int b) {
        return a + b;
    }

    // Если у 2-ух и более default методов интерфейса одинаковая сигнатура, то необходимо переопредить метод
    @Override
    public int someMethod(int a, int b) {
        return Calc1.super.someMethod(a, b);
    }

    public static void main(String[] args) {
        //private static
//        Calc1.doSomething();

        //private
//        doing();
    }
}
