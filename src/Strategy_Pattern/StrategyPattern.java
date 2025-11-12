package Strategy_Pattern;

interface PaymentStrategyI {
    void processPayments();
}

// concrete strategy: credit card
class CreditCardPayment implements PaymentStrategyI {
    @Override
    public void processPayments() {
        System.out.println("Credit Card Payment");
    }
}

//concrete strategy: debit card
class DebitCardPayment implements PaymentStrategyI {
    @Override
    public void processPayments() {
        System.out.println("Debit Card Payment");
    }
}

// concrete strategy: Upi payment
class UpiPayment implements PaymentStrategyI {
    @Override
    public void processPayments() {
        System.out.println("UPI Payment");
    }
}
// concrete strategy : crypto payment
class CryptoPayment implements PaymentStrategyI {
    @Override
    public void processPayments() {
        System.out.println("Crypto Payment");
    }
}


class PaymentServiceII {
    private PaymentStrategyI strategy;
    public void setPaymentStrategy(PaymentStrategyI strategy) {
        this.strategy = strategy;
    }
    public void pay(){
        //polymorphic behaviour
        strategy.processPayments();
    }

}

public class StrategyPattern {
    static void main() {
        PaymentServiceII paymentService = new PaymentServiceII();
        paymentService.setPaymentStrategy(new CryptoPayment());
        paymentService.pay();
    }
}
