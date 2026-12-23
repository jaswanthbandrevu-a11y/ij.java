package week5;

class BankAccount{
    private double balance;

    //setter method

    public void setBalance(double balance) {
        if (balance >= 0){
            this.balance = balance;
        }else{
            System.out.println("Negative balance not allowed");
        }
    }
}

public class BankAccountEx {
}
