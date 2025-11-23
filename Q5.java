package TASK3;

public class Q5 {
	 static int value;

	    static {
	        value = 100;
	        System.out.println("Static Block Executed! Value = " + value);
	    }

	    public static void main(String[] args) {
	        System.out.println("Main method running...");
	    }

}
