package basicpckg;

public class ArmstrongTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int nm=213;
		int temp=nm;
		int sum=0;
		int rm=0;
		{
			while(nm>0)
			{
			   
			rm=nm%10; 
			sum=sum+rm*rm*rm;  
			nm=nm/10;    
	}
	if(temp==sum)
	{
	System.out.println(" Amstrong number");
	}
	else
	{
		System.out.println("Not an amstrong number");	
	}

		}	
	}
}

