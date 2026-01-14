import java.util.*;

interface Motor {
    int capacity = 0;
    void run();
    void consume();
}

class WashingMachine implements Motor {
    public void run() {
        System.out.println("Running");
    }

    public void consume() {
        System.out.println("Consume");
    }
}

public class Q1 {
    public static void main(String[] args) {
        WashingMachine mi = new WashingMachine();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter capacity ");
        int inputCapacity = sc.nextInt();
        System.out.println("Input received : " + inputCapacity);

        mi.run();
        mi.consume();
    }
}