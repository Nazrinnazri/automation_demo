package basicpckg;

import java.util.Scanner;

public class ArrayInt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int[] ar=new int[10];
		System.out.println("Enter numbers :");
		
		for(int i=0;i<10;i++) //i=0, 1
		{
			ar[i]=sc.nextInt(); //a[0]=10; a[1]=20;
			
		}
		System.err.println("Entered numbers are:");
		for(int i=0;i<10;i++)
		{
			System.out.println(ar[i]);
		}
	}

}
