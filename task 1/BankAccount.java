import java.time.LocalDateTime;

public class BankAccount {
    private String OwnerName;
    private int Balance;
    private LocalDateTime OpenDate;
    private boolean isLocked;

    public BankAccount (String ownerName) {
       this.OwnerName = OwnerName;
       this.Balance = 0;
       this.OpenDate = LocalDateTime.now();
       this.isLocked = false;
    }

    public boolean deposit(int amount) {
        if (isLocked || amount <= 0) {
            return false;
        }
        Balance += amount;
        return true;
    }

    public boolean withdraw (int amount) {
        if (isLocked || amount <= 0 || amount > Balance) {
            return false;
        }
        Balance -= amount;
        return true;
    }
    public boolean transfer (BankAccount otherAccount, int amount) {
        if (isLocked || otherAccount.isLocked || amount <= 0 || amount > Balance) {
            return false;
        }
        Balance -= amount;
        otherAccount.Balance += amount;
        return true;
    }

    public int getBalance() {
        return Balance;
    }
    public boolean isLocked() {
        return  isLocked;
    }
    public void setLocked(boolean locked) {
        isLocked = locked;
    }
}
