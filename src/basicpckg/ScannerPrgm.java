package basicpckg;
import java.util.Scanner;

public class ScannerPrgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Number:");
		Scanner sc=new Scanner(System.in);
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		System.out.println("Enter your name:");
		String name=sc.next();
		System.out.println(name);
		System.out.println(a+b);
	}

}
