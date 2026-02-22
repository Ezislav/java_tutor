package c_fromInterview_leetCode.interviewTask.realTask;

import java.util.*;

// from sqlTask1.sql
// Написать метод возвращает имена всех студентов (Student.name), причисленных к учителям из коллекции teachers

public class Task5 {

    public static void main(String[] args) {

        Student student1 = new Student("1", 20L);
        Student student2 = new Student("2", 21L);
        Student student3 = new Student("3", 22L);

        Teacher teacher1 = new Teacher();
        Teacher teacher2 = new Teacher();
        Teacher teacher3 = new Teacher();

        teacher1.addStudents(student1);
        teacher1.addStudents(student2);
        teacher1.addStudents(student3);

        teacher2.addStudents(student3);

        teacher1.getNameOfStudentList();

    }
}

class Teacher {

    public Long id;
    public String name;
    public List<Student> studentsList = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void addStudents(Student student) {
        studentsList.add(student);
    }

    public void getNameOfStudentList() {
        for (Student student : studentsList) {
            System.out.println(student.getName());
        }
    }

}

class Student {

    private String name;
    private Long id;

    public Student(String name, Long id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }
}