package basicpckg;

public class ArrayPrgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr=new int[5];
		arr[0]=10;
		arr[1]=15;
		arr[2]=20;
		arr[3]=25;
		arr[4]=30;
		
		//for(int i=0;i<=4;i++)
		//{
			//System.out.println(arr[i]);
		//}
		
		// for each loop
		for(int temp:arr)
		{
			System.out.println(temp);
		}
		
		
	}

}
