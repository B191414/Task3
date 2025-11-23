package TASK3;

class Student {
    String name;
    static String schoolName;

    Student(String name) {
        this.name = name;
    }
}

public class Q2 {
    public static void main(String[] args) {
        Student.schoolName = "RGUKT Basar";

        Student s1 = new Student("Venky");
        Student s2 = new Student("Raju");
        Student s3 = new Student("Kiran");

        System.out.println(s1.name + " - " + Student.schoolName);
        System.out.println(s2.name + " - " + Student.schoolName);
        System.out.println(s3.name + " - " + Student.schoolName);
    }
}
