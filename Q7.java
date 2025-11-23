package TASK3;

public class Q7 {
    static int staticVar = 10;
    int nonStaticVar = 20;

    public static void main(String[] args) {
        Q7 obj1 = new Q7();
        Q7 obj2 = new Q7();

        obj1.staticVar++;
        obj1.nonStaticVar++;

        System.out.println("Obj1 → static: " + obj1.staticVar + ", non-static: " + obj1.nonStaticVar);
        System.out.println("Obj2 → static: " + obj2.staticVar + ", non-static: " + obj2.nonStaticVar);
    }
}

