package basicpckg;

interface Bank{
	public void Accountno();
	public void Deposit();
	public void Withdraw();
	public void Balance();
}

class SBI implements Bank{

	@Override
	public void Accountno() {
		System.out.println(123456);
		
	}

	@Override
	public void Deposit() {
		System.out.println(50000);
		
	}

	@Override
	public void Withdraw() {
		System.out.println(20000);
		
	}

	@Override
	public void Balance() {
		System.out.println(30000);
		
	}	
	
}

class Federal implements Bank{

	@Override
	public void Accountno() {
		System.out.println(741258963);
		
	}

	@Override
	public void Deposit() {
		System.out.println(25000);
		
	}

	@Override
	public void Withdraw() {
		System.out.println(5000);
		
	}

	@Override
	public void Balance() {
		System.out.println(20000);
		
	}	
	
	
}
public class BankAbstact {

	public static void main(String[] args) {
		SBI obj=new SBI();
		obj.Accountno();
		obj.Deposit();
		
		Federal obj1=new Federal();
		obj1.Accountno();
		obj1.Deposit();

	}

}
