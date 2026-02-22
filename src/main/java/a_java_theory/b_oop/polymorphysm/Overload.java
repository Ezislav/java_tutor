package a_java_theory.b_oop.polymorphysm;

public class Overload {

    public static int calculate(int a, int b) {
        return a + b;
    }

    protected int calculate(int a) {
        return a * 2;
    }

    protected Integer calculate(Integer i) {
        int result = i * 2;
        System.out.println(result);
        return result;
    }

    void calculate(Object o) {
        System.out.println("Object");
    }

    void calculate(String s) {
        System.out.println("String");
    }

    private void calculate() throws RuntimeException {
        System.out.println("doing something");
    }

    public static void main(String[] args) {
        Overload overload = new Overload();

        String s = "string";
        Object a = "hello";
        Integer i = 21;

        overload.calculate();
        overload.calculate(7);

        overload.calculate(a);
        overload.calculate(s);
        overload.calculate(i);

        //static
        calculate(2, 7);
    }
}
