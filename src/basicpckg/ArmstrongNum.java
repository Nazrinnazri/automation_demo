package basicpckg;

public class ArmstrongNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=153;
		int temp=n;
		int rem=0;
		int sum=0;
		
		while(n>0)
		{
		   
		rem=n%10; //153%10= 3   5  1
		sum=sum+rem*rem*rem;   //0+27=27    --(3^3) //27+125=152   //152+1=153
		n=n/10;    //153/10=15  15/10=1  1/10=0
		
			
		}
		if(temp==sum)
		{
		System.out.println("Entered number is an amstrong number");
		}
		else
		{
			System.out.println("Not an amstrong number");	
		}

	}

}
