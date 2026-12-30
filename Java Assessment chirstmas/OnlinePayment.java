import java.util.Scanner;

class Payment {
    double amount;

    Payment(double a) {
        amount = a;
    }

    void processPayment() {
        System.out.println("Payment Processing");
    }
}

class UPIPayment extends Payment {
    UPIPayment(double a) {
        super(a);
    }

    void processPayment() {
        double charge = amount * 0.01;

        System.out.println("Payment Method: UPI");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + (amount + charge));
    }
}

class CardPayment extends Payment {
    CardPayment(double a) {
        super(a);
    }

    void processPayment() {
        double charge = amount * 0.02;

        System.out.println("Payment Method: CARD");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + (amount + charge));
    }
}

public class OnlinePayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        double amount = sc.nextDouble();

        Payment p;

        if (type.equalsIgnoreCase("UPI"))
            p = new UPIPayment(amount);
        else
            p = new CardPayment(amount);

        p.processPayment();
    }
}
