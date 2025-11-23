package TASK3;

class Employee {
    static String company;

    static void setCompany(String c) {
        company = c;
    }
}

public class Q6 {
    public static void main(String[] args) {
        Employee.setCompany("TCS");

        System.out.println("Company: " + Employee.company);
    }
}
