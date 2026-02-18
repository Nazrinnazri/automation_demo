package basicpckg;

public class PrimeorNot {

	public static void main(String[] args) {
		
		        int n = 12;
		        boolean isPrime = true;

		        if (n <= 1)
		            isPrime = false;

		        for (int i = 2; i < n; i++) {
		            if (n % i == 0) {
		                isPrime = false;
		                
		            }
		        }

		        if (isPrime)
		            System.out.println("Prime Number");
		        else
		            System.out.println("Not Prime");
		    }


	}


