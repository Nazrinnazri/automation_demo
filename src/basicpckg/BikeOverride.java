package basicpckg;

interface Bikes {
	public void speed();
	public void acceleration();
	
}
class Pulsar implements Bikes{

	@Override
	public void speed() {
		System.out.println("Pulsar speed");
		
	}

	@Override
	public void acceleration() {
		System.out.println("Pulsar acceleration");
		
	}
	
}
class Bullet implements Bikes{


@Override
public void speed() {
	System.out.println("Bullet speed");
	
}

@Override
public void acceleration() {
	System.out.println("Bullet acceleration");
	
}
}
public class BikeOverride {

	public static void main(String[] args) {
		Bikes obj= new Pulsar ();
		obj.speed();
		obj.acceleration();
	}
}
