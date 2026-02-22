package c_fromInterview_leetCode.interviewTask.taskFromInternet;



public class Task2 {

    // Какой результат будет выведен в консоль?

    abstract static class OurAbstractClass {

        public OurAbstractClass() {
            System.out.println("This is abstract class constructor");
        }
    }

    static class OurDemoClass extends OurAbstractClass {

        public OurDemoClass() {
            System.out.println("This is demo class constructor");
        }
        public static void main(String[] args) {
            OurDemoClass ourDemoClass = new OurDemoClass();
        }
    }

    // Console output:
// This is abstract class constructor
// This is demo class constructor

// Сначала выведется конструктор предка, потом конструктор потомка
}