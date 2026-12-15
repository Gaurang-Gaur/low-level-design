package solid.OpenClosePrinciple;

class OpenClosePrinciple {
    
    // ps.processPayment(new UpiPayment());
    public static void main(String []args){
        PaymentService ps=new PaymentService();
        ps.processPayment(new CardPayment());
    }
}

//Solution is Extension of functinalities by adding interfaces...
interface Payment{
    void pay();
}


class UpiPayment implements Payment {
    public void pay() {
        System.out.println("Paying through UPI");
    }
}

class CardPayment implements Payment {
    public void pay() {
        System.out.println("Paying through Card");
    }
}

class NetBankingPayment implements Payment {
    public void pay() {
        System.out.println("Paying through Net Banking");
    }
}

// class PaymentService{
//     public void processPayment(Payment p){
//         p.pay();
//     }
// }}
class PaymentService {

    public void processPayment(Payment payment) {
        payment.pay();
    }
}