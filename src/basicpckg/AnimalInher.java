package basicpckg;
class Animal1{
	
	public void animalMethod() {
		System.out.println("Animal proprties");
	}
}
class Lion extends Animal1{
	public void lionMethod() {
		System.out.println("Lion proprties");
	}
}

class Tiger extends Animal1{
	public void tigerMethod() {
		System.out.println("Tiger proprties");
	}
}
// Hierarchical Inheritance
public class AnimalInher {
	public static void main(String[] args) {
		Tiger obj=new Tiger();
		obj.tigerMethod();
		obj.animalMethod();
		
		Lion obj1=new Lion();
		obj1.lionMethod();
		obj1.animalMethod();
	}
}
