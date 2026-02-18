package basicpckg;
class Membr extends AccessModifier{
String name;
 int age;
 int PhoneNumber;
String address;
int sal;

 protected void printDetails() {

System.out.println("Name:"+name);
System.out.println("age:"+age);
System.out.println("Ph :"+PhoneNumber);
System.out.println("Address:"+address);
System.out.println("Salary:"+sal);
 }
}


class Emp extends Membr{
			String Memberspecialization;
		}
public class Protectedpgrm {

	public static void main(String[] args) {
		
		Employees ob=new Employees();
		ob.name="Arya";
		ob.age=31;
		ob.PhoneNumber=9876512;
		ob.address="hjhkj";
		ob.sal=24000;
		ob.printDetails ();
		
	}

}
