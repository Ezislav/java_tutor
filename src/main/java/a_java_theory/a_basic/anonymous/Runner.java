package a_java_theory.a_basic.anonymous;

public class Runner {

    public static void main(String[] args) {

    // Чтобы создать объект Dog, нам нужно создать класс Dog
         Dog dog = new Dog();
         dog.eat();
         dog.breath();

         dog.clickListener(new Animal(){
             @Override
             public void eat() {
                 System.out.println("1");
             }
         });

    // Анонимный класс от интерфейса, у него нет собственного типа Cat
        Alive cat = new Alive() {

            @Override
            public void breath() {
                System.out.println("cat is breathing");
            }

            @Override
            public void eat() {
                System.out.println("cat is eating");
            }
        };
        cat.breath();
        cat.eat();

    // Анонимный класс от абстрактного класса
        AbstractAnimal bird = new AbstractAnimal() {

            @Override
            public void eat() {
                System.out.println("bird is eating");
            }
        };
        bird.eat();


    // Анонимный класс от обычного класса
        Animal lizard = new Animal() {

            @Override
            public void eat() {
                super.eat();
            }
        };
        lizard.eat();
    }
}