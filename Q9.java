package TASK3;

public class Q9 {
    static int runCount = 0;

    static void task() {
        runCount++;
        System.out.println("Method executed " + runCount + " times");
    }

    public static void main(String[] args) {
        task();
        task();
        task();
        task();
    }
}
