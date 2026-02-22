package a_java_theory.b_oop.polymorphysm;

public class OverRide extends Parent {

    /*
    Возникнет ошибка компиляции, так как мы изменили сигнатуру метода
    @Override
    public int calculate(int a) {
        return a * 2;
    }
    */

    @Override
    public int calculate(int a, int b) {
        return a * 2;
    }
}

class Parent {

    public int calculate(int a, int b) {
        return a * b;
    }
}
