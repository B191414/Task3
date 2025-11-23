package TASK3;

class Counter {
    static int staticCount = 0;
    int normalCount = 0;

    void incStatic() {
        staticCount++;
    }

    void incNormal() {
        normalCount++;
    }
}

public class Q8 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();

        c1.incStatic();
        c1.incStatic();
        c2.incStatic();

        c1.incNormal();
        c1.incNormal();
        c2.incNormal();

        System.out.println("Static Count: " + Counter.staticCount);
        System.out.println("c1 normal: " + c1.normalCount);
        System.out.println("c2 normal: " + c2.normalCount);
    }
}
