package Assignment;

import java.awt.geom.Arc2D.Double;

class BankAccount1 {
	String AccountHolder = "Rahul";
	int balance = 10000;
	double remaningbalance = 0;

	void withdraw(double amount) throws Exception {
		// amount > 10000
		if (amount > balance) {

			throw new Exception("Insufficent Balance");

		}

		System.out.println("withdraw amount is : " + amount);
		remaningbalance = balance - amount;
		System.out.println("remaningbalance amount is : " + remaningbalance);

	}
}

public class prmg15_exception2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {

			BankAccount1 b = new BankAccount1();
			System.out.println("AccountHolder is : " + b.AccountHolder);
			System.out.println("Current balance is : " + b.balance);
			b.withdraw(15000.00);
		}

		catch (Exception ex) {
			System.out.println(ex.getMessage());
		}

		finally {
			System.out.println("Trancation process completed");
		}

	}

}
