package a_java_theory.a_basic;

public class InitializationBlock {

    {
        System.out.println("a");
    }

    {
        System.out.println("c");
    }

    static {
        System.out.println("b");
    }

    public static void main(String[] args) {
        new InitializationBlock();
    }
}
