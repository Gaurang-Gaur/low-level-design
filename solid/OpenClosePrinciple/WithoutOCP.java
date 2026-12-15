package solid.OpenClosePrinciple;

 class WithoutOCP {
//     Now imagine we want to add Net Banking.

// We have to modify the existing PaymentService class.

// Tomorrow, if we add another payment method, we modify it again.

// This violates OCP.
// Why? Because you had to edit existing logic to support a new payment method for adding new
// functionalities...
// Solution : Extension 
// add interface payment
}

class PaymentService1 {
    // Payment p=new UpiPayment() ; NOTE:Payment is access here as interface default is package public .

    public void pay(String type) {

        if (type.equals("UPI")) {
            System.out.println("Paying through UPI");
        }
        else if (type.equals("CARD")) {
            System.out.println("Paying through Card");
        }
    }
}