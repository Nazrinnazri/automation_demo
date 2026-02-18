package basicpckg;
import java.util.Scanner;

interface Banks{
	public void AccountDetails();
	public void Balance();
	public void Withdraw();
	public void Deposit();
	
	
}
class Federalbnk implements Banks{
	int accnum;
	int balance=100000;
	static String bankName="Federal Bank";
	int withdraw;
	int deposit;
	Scanner sc= new Scanner(System.in);
	

	@Override
	public void AccountDetails() {
	System.out.println("Enter your account number:");
	accnum=sc.nextInt();
	System.out.println("Your account dtails are:"+"\n"+accnum+"\n"+"current balance="+balance);
		
	}

	@Override
	public void Balance() {
		System.out.println("Your current balance is :"+balance);
		
	}

	@Override
	public void Withdraw() {
		System.out.println("Enter the amount to withdraw");
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("Your final balance is "+balance);
		
	}

	@Override
	public void Deposit() {
		System.out.println("Enter the amount to deposite:");
		deposit=sc.nextInt();
		System.out.println("Your final balance is:"+balance);
		
	}	
	
}
public class BankPrgm {

	public static void main(String[] args) {
		Federalbnk ob=new Federalbnk();
		ob.AccountDetails();
		ob.Balance();
		ob.Withdraw();
		ob.Deposit();

	}

}
