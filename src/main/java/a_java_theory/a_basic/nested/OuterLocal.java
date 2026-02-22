package a_java_theory.a_basic.nested;

public class OuterLocal {

    private int x = 10;

    void method() {
        class Local {

            void print() {
                System.out.println("Hello" + x);
            }
        }

        // можно вызвать внутри видимости, внутри метода
        Local local = new Local();
        local.print();
        // или так
        new Local().print();
    }

    // нельзя вызвать снаружи метода
    // new Local().print();
}
