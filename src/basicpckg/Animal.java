package basicpckg;

class Animals{
	
	public void animalMethod() {
		System.out.println("Animal proprties");
	}
}

class Dog extends Animals{
	public void dogMethod() {
		System.out.println("Dog proprties");
	}
}
class pup extends Animals{
	public void pupMethod() {
		System.out.println("puppy proprties");
	}
}
//multiple inheritance
public class Animal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pup ob=new pup();
		ob.pupMethod();
		ob.animalMethod();
		
		Dog ob1=new Dog();
		ob1.dogMethod();
		ob.animalMethod();

	}

}
