package basicpckg;
import java.util.Scanner;
public class SumArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner (System.in);
		
		System.out.println("Enter array size");
		int size=sc.nextInt();
		int[] ar=new int[size];
		int sum=0;
		System.out.println("Entered number:");
		
		for(int i=0;i<size;i++)
		{
			ar[i]=sc.nextInt();
			sum=sum+ar[i];
		}
			System.out.println("Sum of entered numbers="+sum);
			System.out.println("Average of entered numbers="+sum/size);
	}

}
