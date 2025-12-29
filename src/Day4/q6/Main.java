package Capgemini.Day4.q6;

public class Main {
    public static void main(String[] args) {
        BankAccount b=new BankAccount("Rudra", 676767);
        b.deposit(200000);
        b.withdraw(50000);
        System.out.println("Current Balance"+b.getBalance());
        b.applyFee(500);
        System.out.println(b.getBalance());
    }
}
