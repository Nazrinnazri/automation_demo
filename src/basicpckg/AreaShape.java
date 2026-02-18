package basicpckg;

public class AreaShape {
	
	public static void main(String[] args) {

		AreaShape obj=new AreaShape();
		obj.tri();
		obj.cir(5);
		int s=obj.squ();
		System.out.println("Area of square ="+s);
		int d=obj.rec(5, 5);
		System.out.println("Area of rectangle ="+d);
	}
	//method without return type and parameters
	public void tri() {
		int b=10,h=20;
		double ar=0.5*b*h;
		System.out.println("Area of Triangle ="+ar);
}
	//method without return type and with parameters
	public void cir(int r) {
		double c=3.14*r*r;
		System.out.println("Area of circle ="+c);
}
	//method with return type and without parameters
	public int  squ() {
		int a=10,s;
		s=a*a;
		return s;
	}
	public int rec(int l,int b) {
		
		int c=l*b;
		return c;
		
	}	
}
