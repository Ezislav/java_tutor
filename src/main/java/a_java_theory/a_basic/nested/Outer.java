package a_java_theory.a_basic.nested;

public class Outer {

    Outer outer = new Outer();
    // Правильно создавать объект внутреннего класса так внутреннего класс напрямую привязан к внешнему объект
    // Не может существовать без объекта внешнего класса, хранит неявную ссылку на Outer.this
    Outer.Inner inner = outer.new Inner();

    class Inner {

        private int x = 10;

        void print() {
            System.out.println("print some info " + x);
        }

    }



}
