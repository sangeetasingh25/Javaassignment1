import java.util.Scanner;

public class InsurancePremiumCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        double amount = sc.nextDouble();
        int claims = sc.nextInt();

        double rate, charge, bonusRate = 0;

        if (type.equalsIgnoreCase("Domestic")) {
            rate = (amount < 100000) ? 0.003 : 0.0025;
            charge = 50;
            if (claims == 0) bonusRate = 0.10;
        } 
        else { 
            rate = (amount < 250000) ? 0.005 : 0.0075;
            charge = 80;
            if (claims == 0) bonusRate = 0.15;
        }

        double total = amount * rate + charge;
        total -= total * bonusRate;

        System.out.printf("%.2f\n", total);

        sc.close();
    }
}