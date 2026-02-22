package a_java_theory.a_basic.interfac.example;

public class Main {

    public static void main(String[] args) {

        Ulator ulator1 = new Ulator();
        ulator1.sum(2, 2);

        //Вызываем метод напрямую у интерфейса, по другому нельзя - ошибка компиляции
        System.out.println(Calc1.circleArea(4));

    }
}
