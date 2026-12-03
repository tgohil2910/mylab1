package com.scet;

public class Lab01App {
    public static String describeStudent(String name, int marks) {
        var student = new Student(name, marks);
        return String.format("Student{name='%s', marks=%d}", student.getName(), student.getMarks());
    }

    public static void main(String[] args) {
        System.out.println(describeStudent("Aarvi", 92));
    }
}
