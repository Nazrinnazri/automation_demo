package basicpckg;

public class Constructor {
	int emp_id;
	String Name;
	String Department;
	
	public  Constructor(int emp_id,String Name,String Department){
		
		this.emp_id=emp_id;
		this.Name=Name;
		this.Department=Department;
		
	}
	public void Details() {
		System.out.println("Employee id="+emp_id);
		System.out.println("Name ="+Name);
		System.out.println("Department="+Department);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constructor obj1=new Constructor(101,"Aman","HR");	
		obj1.Details();
		Constructor obj2=new Constructor(102,"Asif","Tester");	
		obj2.Details();
	}

}
