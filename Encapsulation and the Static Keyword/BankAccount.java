
public class BankAccount {
	public String name;
	public int id;
	private double balance;
	
	public static int totalAccounts;
	
	public BankAccount(String n,int i,double b) {
		totalAccounts++;
		this.name = n;
		this.id = i;
		this.balance = b;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double b) {
		this.balance = b;
	}
}
