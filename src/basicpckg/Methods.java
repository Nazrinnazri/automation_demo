package basicpckg;

public class Methods {

	public static void main(String[] args) {
		Methods obj=new Methods();
		obj.add();
		obj.sub(50,30);
		int m=obj.mul();
		System.out.println("Mul ="+m);
		double d=obj.div(50, 2.0);
		System.out.println("Div ="+d);
		
	}
	//method without return type and parameters
	public void add() {
		int a=10,b=20;
		int sum=a+b;
		System.out.println("Add ="+sum);
}
	//method without return type and with parameters
	public void sub(int a,int b) {
		int c= a-b;
		System.out.println("Sub ="+c);
}
	//method with return type and without parameters
	public int  mul() {
		int a=10,b=20,c;
		c=a*b;
		return c;
	}
		
	//method with return type and with parameters
	public double div(double a,double b) {
	
		double c=a/b;
		return c;
		
	}
}