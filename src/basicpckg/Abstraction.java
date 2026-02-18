package basicpckg;
abstract class Carsss{
abstract public void mileage();
public void speedLimit()

{
	System.out.println("Car speed limit");
}
}
class Kia extends Carsss{

	@Override
	public void mileage() {
		System.out.println("Kia - mileage");
	
	}
	
}
class Lexus extends Carsss{

	@Override
	public void mileage() {
		System.out.println("Lexus - mileage");
		
	}
	
}
public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Kia obj=new Kia();
		obj.speedLimit();
		obj.mileage();

	}

}
