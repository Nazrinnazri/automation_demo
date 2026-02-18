package basicpckg;

public class SwappingPrgm {

	public static void main(String[] args) {
		
		//Q1: a=30 b=20 c
		
		int a=30;
		int b=20;
		int c=a;
		a=b;
		b=c;
		System.out.println("a="+a);
		System.out.println("b="+b);
		
		//Q2: without variable c ?
		int a1=20,b1=10;
		 a1=a1+b1; //
		 b1=a1-b1;
		 a1=a1-b1;
		 System.out.println("a="+a1);
		 System.out.println("b="+b1);
		 
	}	 

}
