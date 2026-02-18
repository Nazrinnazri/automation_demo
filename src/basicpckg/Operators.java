package basicpckg;

public class Operators {

	public static void main(String[] args) {
		// Arithmetic Operators   +,-,*,/,%
		int a=40;
		int b=20;
		
		System.out.println(" a+b="+(a+b));
		System.out.println(" a-b="+(a-b));
		System.out.println(" a*b="+(a*b));
		System.out.println(" a/b="+(a/b)); //returns quotient
		System.out.println(" a%b="+(a%b)); //returns remainder
		
		//Relational Operators <,>,<=,>=,==,!=
		
		int v1=30,v2=25;
		System.out.println("v1>v2="+(v1>v2));
		System.out.println("v1<v2="+(v1<v2));
		System.out.println("v1<=v2="+(v1<=v2));
		System.out.println("v1>=v2="+(v1>=v2));
		System.out.println("v1!=v2="+(v1!=v2));
		System.out.println("v1==v2="+(v1==v2));
		
		//Assignment Operators
		int c=a; //c=40
		System.out.println(a+=b); // a=a+b; 40+20=60 ,a=60
		System.out.println(a-=b); // a=a-b; 60-20=40 ,a=40
		System.out.println(a*=b); // a=a*b; 40*20=800 ,a=800
		System.out.println(a/=b); // a=a/b; 800/20=40 ,a=40
		
		//Logical Operators
		// A	B	A&&B	A||B	!A	!B
		// 0	0	0
		// 1	0	0
		// 0	1	0
		// 1	1	1
		
		
		
		String userName="Misri";
		String passWord="Mis123";
		
		System.out.println( userName=="Misri" && passWord=="Mis13"); //false
		System.out.println( userName=="Misri" && passWord=="Mis123");
		System.out.println( userName=="Misri" || passWord=="Mis13"); //true
		System.out.println( userName=="Misri" || passWord=="Mis123");
		System.out.println(!( userName=="Misri")); //false
		System.out.println(!( userName=="Misi"));
		
		
		
		
		//Unary Operators ++,--,
		// ++ = increment by 1, -- = decrement by 1, pre-increment and post decrement
		
		int v3=4;
		System.out.println(v3++); //4
		System.out.println(++v3); //6
		System.out.println(v3--); //6
		System.out.println(--v3); //4
		
		// Ternary Operators ? :
		// variable_name=condition?exp1:exp2
		int c1=45,d1=25;
		String s1=c1>d1?"c1 is greater":"d1 is greater";
		System.out.println(s1);
		
		
		
		
				
		
			
	}

}
