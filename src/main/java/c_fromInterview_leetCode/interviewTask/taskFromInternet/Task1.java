package c_fromInterview_leetCode.interviewTask.taskFromInternet;

import org.junit.jupiter.api.Test;

public class Task1 {

    //Какой результат выведет вызов метода foo()?

    @Test
    void foo() {

        String m = "Hello";
        System.out.print(m);
        bar(m);
        System.out.print(m);
    }

    void bar(String m) {
        m += " World!";
    }

//    Output:
//    HelloHello
//    Строки в Java являются неизменяемыми (immutable). Это значит, что операция m += " World!"; создаёт новую строку, но не изменяет исходную строку m
//
//    код выводит "HelloHello" потому, что изменение строки в методе bar не влияет на строку, переданную в метод foo

}