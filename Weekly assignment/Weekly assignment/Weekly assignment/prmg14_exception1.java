package Assignment;

import java.awt.geom.Arc2D.Double;

class BankAccount {
	String AccountHolder = "Rahul";
	int balance = 10000;
	double remaningbalance = 0;

	void withdraw(double amount) {
		System.out.println("withdraw amount is : " + amount);
		remaningbalance = balance - amount;
		System.out.println("remaningbalance amount is : " + remaningbalance);
	}
}

public class prmg14_exception1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			BankAccount b = new BankAccount();
			System.out.println("AccountHolder is : " + b.AccountHolder);
			System.out.println("Current balance is : " + b.balance);
			b.withdraw(3000);
		}

		catch (Exception ex) {
			System.out.println(ex.getMessage());
		}

		finally {
			System.out.println("Trancation process completed");
		}

	}

}
