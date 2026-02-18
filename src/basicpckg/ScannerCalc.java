package basicpckg;

import java.util.Scanner;

public class ScannerCalc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter Number:");
		Scanner sc=new Scanner(System.in);
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		System.out.println("Enter operator:+,-,*,/");
		
	
		
		String num=sc.next();
		String calc=sc.next();
		System.out.println(num);
		System.out.println(num + calc);
	}

}
