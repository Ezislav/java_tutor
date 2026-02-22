package a_java_theory.b_oop.incapsulation;

public class GettersAndSetters {

    // Внутренние поля класса должны быть private
    private String firstName;
    private int age;

    public GettersAndSetters(String firstName, int age) {
        this.firstName = firstName;
        this.age = age;
    }

    // Удобный метод получения значения в другом классе
    public String getFirstName() {
        return firstName;
    }

    // Если вдруг у нас значение объекта изменилось, то в другом классе мы можем изменить поле с помощью сеттера
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("age is not valid");
        }
    }

    public static void main(String[] args) {
        GettersAndSetters gettersAndSetters = new GettersAndSetters("Andrey",  27);
        gettersAndSetters.setAge(-12);

        System.out.println(gettersAndSetters.getFirstName());
    }
}