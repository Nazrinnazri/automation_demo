package basicpckg;
import java.util.Scanner;

public class SentenceReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		        Scanner sc = new Scanner(System.in);
		        System.out.println("Enter a string:");
		        String s = sc.nextLine();

		        String[] v = s.split(" ");

		        for (int i = v.length - 1; i >= 0; i--) {
		            System.out.print(v[i] + " ");
		        }
		    }
		

	}


