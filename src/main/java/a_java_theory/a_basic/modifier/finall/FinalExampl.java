package a_java_theory.a_basic.modifier.finall;

public class FinalExampl {

    public static void main(String[] args) {
        int x = 10;

        Runnable r = () -> {
            System.out.println(x);
        };
//        x = 20;
    }

    /*
    final int a;

    public FinalExampl(int a) {
        this.a = a;
    }
    */

    /*
    public static void main(String[] args) {

        final ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");

        list = new ArrayList<>();

    }
    */

    /*
    {
        FinalExampl finalExampl = new FinalExampl(4);
        finalExampl.a = 4;
    }
    */

    /*
    @Override
    final void method() {
        System.out.println("***");
    }
    */
}

class Parent {

    final void method() {
        System.out.println("doing something");
    }
}