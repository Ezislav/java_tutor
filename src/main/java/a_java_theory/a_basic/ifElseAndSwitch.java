package a_java_theory.a_basic;

public class ifElseAndSwitch {

    public static void main(String[] args) {
    }

    // If/else конструкции
    private void ifElseConstruction() {

        int x = 5;

        // Простой if
        if (x > 4) {
            System.out.println("x greater than 4");
        }

        // if / else
        if (x < 4) {
            System.out.println("x less than 4");
        } else {
            System.out.println("x greater than 4");
        }

        // if / else if / else
        if (x == 1) {
            System.out.println("smth text");
        } else if (x == 2) {
            System.out.println("smth text");
        } else if (x == 3) {
            System.out.println("smth text");
        } else {
            System.out.println("smth text");
        }

        // тернарный оператор - (условие) ? true : false
        int a = 10;
        String result = (a > 5) ? "Больше" : "Меньше";

        // switch (альтернатива if/else)
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Понедельник");
                break;
            case 2:
                System.out.println("Вторник");
                break;
            case 3:
                System.out.println("Среда");
                break;
            default:
                System.out.println("Неизвестный день");
        }
    }
}