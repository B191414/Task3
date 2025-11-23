package TASK3;

public class Q1 {
	static int count = 0;

    Q1() {
        count++;  // increment when object is created
    }

    public static void main(String[] args) {
        new Q1();
        new Q1();
        new Q1();
        new Q1();
        new Q1();

        System.out.println("Final Count = " + count);
    }

}
