package TASK3;

class Helper {
    static int sharedValue = 50;
}

class Worker {
    void update() {
        Helper.sharedValue += 10;
    }
}

public class Q10 {
    public static void main(String[] args) {
        Worker w1 = new Worker();
        Worker w2 = new Worker();

        w1.update();
        w2.update();

        System.out.println("Final Shared Value = " + Helper.sharedValue);
        System.out.println("Checking the github updation");    }
}
