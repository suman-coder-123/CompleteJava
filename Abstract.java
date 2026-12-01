public class Abstract {
    public static void main(String[] args) {
        System.out.println("abstraction");


        // SBI s = new SBI();
        // s.bankdetails();
        // s.getInterestRate();

        // HDFC h = new HDFC();
        // h.bankdetails();
        // h.getInterestRate();


        // Payment p;

        // p = new UPI();
        // p.pay();

        // p= new CreditCard();
        // p.pay();



        MyATM atm = new MyATM();

        atm.useATM(1234, 2000);
        atm.useATM(12345, 3000);
    }
}



// abstract class Bank{
//     abstract void getInterestRate();

//     void bankdetails() {
//         System.out.println("welcome to Banking system");
//     }
// }

// class SBI extends Bank{
//     void getInterestRate() {
//         System.out.println("SBI  interest rate : 7%");
//     }
// }


// class HDFC extends Bank{
//     void getInterestRate() {
//         System.out.println("hdfc interest rate : 7.5%");
//     }
// }





// interface Payment {
//     void pay();
// }


// class UPI implements  Payment{
//     public void pay() {
//         System.out.println("payment through upi");
//     }
// }


// class CreditCard implements  Payment{
//     public void pay() {
//         System.out.println("payment through card");
//     }
// }






abstract class ATM {
    // user 
    abstract void withdraw(double amount);

    /// hidden
    private boolean  verifypin(int pin) {
        int correctPin = 12345;
        return pin == correctPin;
    }

    private  void updatedBalance(double amount) {
        System.out.println("balance updated");
    }

    public void useATM(int pin , double amount) {
        if (verifypin(pin)) {
            if (amount <=10000) {
                withdraw(amount);
                updatedBalance(amount);
            } else {
                System.out.println("withdraw limit exceeded");
            }
        } else {
            System.out.println("invalid PIN");
        }
    }
}


class MyATM extends  ATM {
    void withdraw(double amount) {
        System.out.println("please collect your cash : " + amount);
    }
}