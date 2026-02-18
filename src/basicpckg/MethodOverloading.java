package basicpckg;

public class MethodOverloading {

	public void add() {
		int a=10,b=20,c;
		c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b) {
		
		int c=a+b;
		System.out.println(c);
	}
public void add(double a,double b) {
		
		double c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		
		MethodOverloading obj=new MethodOverloading();
		obj.add();
		obj.add(10, 20);
		obj.add(2.5, 15);
	}

}
