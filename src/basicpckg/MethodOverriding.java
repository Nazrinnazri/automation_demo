package basicpckg;

class Parent1{
	public void job() {
		System.out.println("Engg");
	}
}
class Son extends Parent1{

	@Override
	public void job() {
		System.out.println("Dr");
		super.job();
	}
	
}
public class MethodOverriding {

	public static void main(String[] args) {
		Son obj=new Son();
		obj.job();

	}

}
