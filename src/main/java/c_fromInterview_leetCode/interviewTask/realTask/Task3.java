package c_fromInterview_leetCode.interviewTask.realTask;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Нужно при помощи стримов отфильтровать список, убрать из него элементы начинающиеся на B

public class Task3 {

    public static void main(String[] args) {


        List<String> list = new ArrayList<String>(Arrays.asList("A", "B", "C", "CA", "BB", "DD"));

    }

    //    Solution:
/*    public static void main(String[] args) {


        List<String> list = new ArrayList<String>(Arrays.asList("A", "B", "C", "CA", "BB", "DD"));

        List<String> result = list.stream().filter(s -> !(s.startsWith("B"))).toList();
        System.out.println(result);

//        Output:
        //[A, C, CA, DD]
    }*/
}
