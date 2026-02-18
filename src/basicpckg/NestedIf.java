package basicpckg;

public class NestedIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int age=18;
		int weight=50;
		if(age>=18)
		{
			if( weight>=50)
			{
				System.out.println("Eligible for blood donation");
			
			}
		
		else
		{
			System.out.println("Not eligible,under weight");
		}
	}
	
	else
	{
		System.out.println(" Not eligible for blood donation");
	}
	}
	

}
