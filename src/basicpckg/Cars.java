package basicpckg;

public class Cars {
	String Model;
	String Color;
	String Brand;
	public static void main(String[] args) {
		Cars ob1=new Cars();
		ob1.Model="Innova crysta";
		ob1.Color="Black";
		ob1.Brand="Toyota";
		ob1.CarDetails();
		
		Cars ob2=new Cars();
		ob2.Model="Mustang";
		ob2.Color="Blue";
		ob2.Brand="Ford";
		ob2.CarDetails();
		
		Cars ob3=new Cars();
		ob3.Model="Hyrider";
		ob3.Color="White";
		ob3.Brand="Toyota";
		ob3.CarDetails();
	}
	public void CarDetails() {
		System.out.println(Model);
		System.out.println(Color);
		System.out.println(Brand);
	}

}

