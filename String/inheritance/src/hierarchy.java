class Animal {
	void eat()
	{
		System.out.println("Animal is eating");
	}
}

class Dog extends Animal{
	void bark()
	{
		System.out.println("Dog is barking");
	}
}
class cat extends Animal{
	void weep()
	{
		System.out.println("cat can meow");
	}
}
public class hierarchy {
	
	public static void main(String args[])
	{
		Dog d=new Dog();
		d.eat();
		d.bark();
		
		cat c=new cat();
		c.weep();
		c.eat();
	}
}
