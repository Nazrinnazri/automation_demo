package basicpckg;
import java.util.Scanner;
public class TaskMethods {

	public static void main(String[] args) {
		// Reverse Hai
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a string : ");
		String s=sc.next();
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		
		System.out.println("Reversed  string : "+rev);
		
		
	}

}
