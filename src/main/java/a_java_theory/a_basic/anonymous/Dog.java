package a_java_theory.a_basic.anonymous;

public class Dog implements Alive{

    @Override
    public void breath() {
        System.out.println("dog is breathing");
    }

    @Override
    public void eat() {
        System.out.println("dog is eating");
    }

    public void clickListener(Animal animal) {
        System.out.println("Button is pressed");
        animal.eat();
    }
}
