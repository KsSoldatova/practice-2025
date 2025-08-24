public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Eva");
        BankAccount acc2 = new BankAccount("Austin");

        System.out.println("Deposit 500 to Eva: " + acc1.deposit(500));
        System.out.println("Deposit 1000 to Austin: " + acc2.deposit(1000));

        System.out.println("Withdraw 500 from Austin: " + acc2.withdraw(500));
        System.out.println("Austin balance: " + acc2.getBalance());

        System.out.println("Transfer 100 from Eva to Austin: " + acc1.transfer(acc2, 100));
        System.out.println("Eva balance: " + acc1.getBalance());
        System.out.println("Austin balance: " + acc2.getBalance());

        acc1.setLocked(true);
        System.out.println("Attempt to deposit to locked account: " + acc1.deposit(300));
    }


}