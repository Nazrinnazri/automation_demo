package basicpckg;
// Single inheritance
class Parent{
	int age;
	public void ParentMethod() {
		System.out.println("Parent proprties");
	}
}

	class Child extends Parent{
		public void ChildMethod() {
			System.out.println("Child proprties");
		}
	}
	public class SingleParent{
		public static void main(String[] args) {
			Child obj=new Child();
			obj. ChildMethod();
			obj. ParentMethod();
		
		}
	}