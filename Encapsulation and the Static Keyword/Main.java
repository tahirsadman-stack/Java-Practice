
public class Main {

	public static void main(String[] args) {
		BankAccount b1 = new BankAccount("Alice",1,500);
		
		System.out.println("Name of user in b1: "+ b1.name);
//		System.out.println("Balance of user in b1: "+ b1.balance);
//		b1.balance =1000;
		
		
		System.out.println("Number of accounts "+b1.totalAccounts);
		
		System.out.println("Alice Balance "+ b1.getBalance());
		b1.setBalance(800);
		System.out.println("Alice Balance "+ b1.getBalance());
		
		BankAccount b2 = new BankAccount("Bob",2,300);
		
		b2.name = "Sam";
		
//		b2.balance = 1000;
		b1.totalAccounts = 15;
		System.out.println("Number of accounts "+b2.totalAccounts);
		System.out.println("Number of accounts "+BankAccount.totalAccounts);
	}

}
