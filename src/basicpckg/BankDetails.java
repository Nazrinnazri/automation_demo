package basicpckg;

public class BankDetails {
	int accNum;
	String Name;
	int balance;
	String Branch;
	public static void main(String[] args) {
		
	
	BankDetails ob1=new BankDetails();
			ob1.accNum=11001;
			ob1.Name="Abi";
			ob1.Branch="SBI";
			ob1.Details();
			
			BankDetails ob2=new BankDetails();
			ob2.accNum=12001;
			ob2.Name="Aswathi";
			ob2.Branch="SBI";
			ob2.Details();
			
			
		}
		public void Details() {
			System.out.println(accNum);
			System.out.println(Name);
			System.out.println(Branch);
		}

}
