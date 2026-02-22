package a_java_theory.b_oop.abstraction;

public class ExampleFromInterface implements AbstractInterface {

    public static void main(String[] args) {
        ExampleFromInterface exampleFromInterface = new ExampleFromInterface();
        exampleFromInterface.sayHello(24);
    }

    /*
    @Override
    public void sayHello() {
        System.out.println("Say Hello from Child");
    }
    */

    @Override
    public void sayHello(int MAX_SIZE) {
        System.out.println(MAX_SIZE);
    }
}