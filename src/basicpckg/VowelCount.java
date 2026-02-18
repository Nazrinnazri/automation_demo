package basicpckg;
import java.util.Scanner;
public class VowelCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Number of vowels: " );
		String wrd=sc.next();
		VowelCount obj=new VowelCount();
		int vcount=obj.VowelCount(wrd);
		 System.out.println("Number of vowels: " +vcount);
	}
		
		public int VowelCount(String wrd) {
		int count=0;
		
		 for (int i = 0; i < wrd.length(); i++) {
	            char ch = wrd.charAt(i);
	            if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
	                count++;
	        }
	       
	    return count;
	
	}

}
