package day9;


    interface Payment {
    void pay(double amount);
}

class UPI implements Payment {
    public void pay(double amount) {
        System.out.println("UPI Payment: ₹" + amount);
    }
}

class CreditCard implements Payment {
    public void pay(double amount) {
        System.out.println("Credit Card Payment: ₹" + amount);
    }
}

class Wallet implements Payment {
    public void pay(double amount) {
        System.out.println("Wallet Payment: ₹" + amount);
    }
}

public class PaymentApp {
    public static void main(String[] args) {
        Payment[] payments = {
            new UPI(),
            new CreditCard(),
            new Wallet()
        };

        for(Payment p : payments) {
            p.pay(1000);
        }
    }
}

