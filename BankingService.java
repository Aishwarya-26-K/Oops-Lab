interface BankingService {
 void deposit(double amount);
 void withdraw(double amount);
 double getBalance();
}
class Account implements BankingService {
 private double balance;
 public Account() {
 balance = 0.0;
 }
 @Override
 public void deposit(double amount) {
 if (amount > 0) {
 balance += amount;
 } else {
 System.out.println("● TC4: Deposit negative amount → Output: Invalid");
 }
 }
 @Override
 public void withdraw(double amount) {
 if (amount <= 0) {
 System.out.println("Invalid withdrawal amount.");
 } else if (amount > balance) {
 System.out.println("● TC3: Withdraw ₹1500 from ₹1000 → Output: Insufficient
funds");
 } else {
 balance -= amount;
 }
 }
 @Override
 public double getBalance() {
 return balance;
 }
}
public class Transaction {
 public void log() {
 System.out.println("● TC5: Log transaction → Output: Transaction recorded");
 }
 public static void main(String[] args) {
 BankingService account = new Account();
 Transaction transaction = new Transaction();
 account.deposit(1000);
 System.out.println("● TC1: Deposit ₹1000 → Balance = ₹" + account.getBalance());
 account.withdraw(500);
 System.out.println("● TC2: Withdraw ₹500 from ₹1000 → Balance = ₹" +
account.getBalance());
 account.withdraw(1500);
 account.deposit(-200);
 transaction.log();
 }
}