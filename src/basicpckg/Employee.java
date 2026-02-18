package basicpckg;

public class Employee {
	int emp_id;
	String Name;
	String Designation;
	int Salary;
	int leaves_per_month;
	String Qualification;

	public static void main(String[] args) {
		Employee ob1=new Employee();
		ob1.emp_id=001;
		ob1.Name="Maya";
		ob1.Designation="HR";
		ob1.Qualification="Mtech";
		ob1.empDetails();
		
		Employee ob2=new Employee();
		ob2.emp_id=002;
		ob2.Name="Alif";
		ob2.Designation="Developer";
		ob2.Qualification="Btech";
		ob2.empDetails();
		
	
	}
	public void empDetails() {
		System.out.println(emp_id);
		System.out.println(Name);
		System.out.println(Designation);
	}

}
