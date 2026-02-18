package basicpckg;

public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String wrd="hello";
		int count=0;
		
		 for (int i = 0; i < wrd.length(); i++) {
	            char ch = wrd.charAt(i);
	            if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
	                count++;
	        }
	        System.out.println("Number of vowels: " + count);
	    }
	}

       
