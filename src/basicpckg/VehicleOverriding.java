package basicpckg;

class Vehicle{
	public void drive() {
		System.out.println("cars");
	}
}
class Car extends Vehicle{

	@Override
	public void drive() {
		System.out.println("To repairing a car");
		super.drive();
	}

	
	
}

public class VehicleOverriding {

	public static void main(String[] args) {
		Car obj=new Car();
		obj.drive();

	}

}
