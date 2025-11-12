package Strategy_Pattern;

class PaymentService{
    public void processPayment(String paymentMethod){
        if(paymentMethod.equals("Credit-Card")){
            System.out.println("Credit Card Payment");
        }
        else if(paymentMethod.equals("DebitCard")){
            System.out.println("Debit Card Payment");
        }
        else if(paymentMethod.equals("UPI")){
            System.out.println("UPI Payment");
        }
        else
            {
            System.out.println("Invalid Payment Method");
            }
    }
}


public class WithoutStrategyPattern {
    static void main() {
        PaymentService paymentService = new PaymentService();
        paymentService.processPayment("Credit-Card");
        paymentService.processPayment("DebitCard");
    }
}
