package a_java_theory.a_basic.nested;

public class StaticOuter {

    static int x = 10;

    static class StaticInner {

        void print() {
            System.out.println("print some info " + x);
        }
    }

    StaticOuter staticOuter = new StaticOuter();
    // Создание объекта, не зависит от состояния объекта внешнего класса
    StaticOuter.StaticInner staticInner = new StaticOuter.StaticInner();
}
