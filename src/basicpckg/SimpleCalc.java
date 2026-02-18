package basicpckg;

public class SimpleCalc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10;
		int b=5;
		
		char calc='+' ;
		
		switch(calc)
		{
		case '+':
		System.out.println("Result="+(a+b));
		break;
		case '-':
		System.out.println("Result="+(a-b));
		break;
		case '*':
		System.out.println("Result="+(a*b));
		break;
		case '/':
		System.out.println("Result="+(a/b));
		break;
		}
	}
}
