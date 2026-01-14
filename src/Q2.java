import java.util.*;

interface M {
    void earnings(double basic);
    void deductions(double basic);
    void bonus(double basic);
}

abstract class Manager implements M {
    public void earnings(double basic) {
        double total = basic + (0.8 * basic) + (0.15 * basic);
        System.out.println("Earnings - " + (int)total);
    }

    public void deductions(double basic) {
        double total = (0.12 * basic);
        System.out.println("Deduction - " + (int)total);
    }
}

class Substaff extends Manager {
    public void bonus(double basic) {
        double bonus = (0.5 * basic);
        System.out.println("Bonus - " + (int)bonus);
    }
}

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter basic: ");
        double basic = sc.nextDouble();


        Substaff ni = new Substaff();
        ni.earnings(basic);
        ni.deductions(basic);
        ni.bonus(basic);
    }
}