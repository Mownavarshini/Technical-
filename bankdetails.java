package oops;

public class bankdetails {


	    static class BankAccount {
	        int accountNumber;
	        String accountHolder;
	        int balance;

	        void deposit(int amount) {
	            balance=balance+amount;
	        }

	        void withdraw(int amount) {
	            if(amount<=balance) {
	                balance=balance-amount;
	            }
	            else {
	                System.out.println("Insufficient balance");
	            }
	        }

	        void displayBalance() {
	            System.out.println("Balance:"+balance);
	        }
	    }

	    public static void main(String[] args) {
	        BankAccount b=new BankAccount();

	        b.accountNumber=101;
	        b.accountHolder="Mowna";
	        b.balance=5000;

	        b.deposit(2000);
	        b.withdraw(1000);
	        b.displayBalance();
	    }
	

}
