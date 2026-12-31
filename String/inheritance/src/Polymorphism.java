class Animal{
	void sound()
	{
		System.out.println("Animal makes sound");
	}
}

class Dogs extends Animal{
	void sound()
	{
		System.out.println("Dog is barking");
	}
}

class cat extends Animal{
	void sound()
	{
		System.out.println("Cat is Meowing");
	}
}
public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dogs d=new Dogs();
		d.sound();
		cat c=new cat();
		c.sound();
	}

}
