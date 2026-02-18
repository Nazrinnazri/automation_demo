package basicpckg;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		String s1="Hello how Are you";
		String s2="hello";
		
		//concat()
		System.out.println(s . concat (s1));
		System.out.println(3+5+s+8+2+s1);
		
		//contains()
		System.out.println(s1.contains(s));
		System.out.println(s1.contains(s2));
		
		//equals & equalsIgnoreCase
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//startsWith & endsWith
		System.out.println(s1.startsWith("Hello"));
		System.out.println(s1.endsWith("you"));
		
		//trim()
		String s4="        Welcome";
		System.out.println(s4);
		System.out.println(s4.trim());
		
		//length()
		String s5="Good morning";
		System.out.println(s5.length());
		
		//charAt()
		System.out.println(s5.charAt(5));
		
		//substring()
		System.out.println(s5.substring(0,4));
		
		//split()
		String s6="Hello welcome to luminar";
		String [] ar=s6.split(" ");
		for(String v:ar)
		{
			System.out.println(v);
		}
		
		//toCharArray()
		char[]  c=s6.toCharArray();
		for(char v1:c)
		{
			System.out.println(v1);
		}
		
		//replace
		System.out.println(s6.replace("Hello","Hi"));
		
		//toUpperCase & toLowerCase
		System.out.println(s6.toUpperCase());
		System.out.println(s6.toLowerCase());
		
		
		
	}

}
