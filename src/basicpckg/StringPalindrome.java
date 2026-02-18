package basicpckg;

import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) {
		//Palindrome or not 		
		Scanner sc= new Scanner(System.in);
				System.out.println("Enter a string : ");
				String s=sc.next();
				String rev="";
				
				String [] ar=s.split(" ");
				for(String v:ar)
				{
					System.out.println(v);
				}
				
				for(int i=s.length()-1;i>=0;i--)
				{
					rev=rev+s.charAt(i);
				}
							
				System.out.println("Reversed  string : "+rev);
				if(s.equals(rev))
				{
					System.out.println("Entered  string is a palindrome");	
				}
				else
				{
					System.out.println("Entered  string is not a palindrome");
				}		
	}
}
