package basicpckg;

public class ForLoop {

	public static void main(String[] args) {
		// Iterative statements

		for(int i=1;i<=10;i++)
		{
			System.out.println("Nazrin");
		}
		// print 1 to 10
		for(int j=1;j<=10;j++)
		{
			System.out.println(j);
		}
		
		// print 5 multiplication 
		for(int i=1;i<=10;i++)
		{
			System.out.println(i+"*5="+i*5);
		}
		
		// print * * *
		//		 * * *
		//		 * * * 
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
			System.out.print(" * ");
		}
			System.out.println();
		}
		
		// print * 
		//		 * * 
		//		 * * * 
		//		 * * * *
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=i;j++)
			{
			System.out.print(" * ");
		}
			System.out.println();
		}
		
		
		// print 1
		//		 2 3 
		//		 4 5 6
				
		int a=1;
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
			System.out.print(a+ " ");
			a++;
			
		}
			System.out.println();
		}
		
		
		
	}

}
