package basicpckg;

class Members{
String name;
int age;
int PhoneNumber;
String address;
int sal;

 public void printDetails() {

System.out.println("Name:"+name);
System.out.println("age:"+age);
System.out.println("Ph :"+PhoneNumber);
System.out.println("Address:"+address);
System.out.println("Salary:"+sal);
 }
}

	


class Employees extends Members{
			String Memberspecialization;
		}
class Manager extends Members{
			String deptSpecialization;
		}


		public class Member {
			
			public static void main(String[] args) {
				Employees ob=new Employees();
				ob.name="Aradhya";
				ob.age=34;
				ob.PhoneNumber=98765;
				ob.address="hdnfk";
				ob.sal=24000;
				ob.printDetails ();
				
			
				Manager ob1=new Manager();
				ob1.name="akila";
				ob1.age=24;
				ob1.PhoneNumber=98765432;
				ob1.address="dhjfjjkkkd";
				ob1.sal=40000;
				ob1.printDetails ();
	}
			}

		
