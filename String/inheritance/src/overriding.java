class Animal1{
	void sound()
	{
		System.out.println("Animals makes sound");
	}
}

class Dog1 extends Animal1{
	@Override
	void sound()
	{
		System.out.println("Dog is Barking");
	}
}

class Cat1 extends Animal1{
	@Override
	void sound()
	{
		System.out.println("Cat is Meowing");
	}
}

public class overriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog1 d =new Dog1();
		d.sound();
		Cat1 c=new Cat1();
		c.sound();
	}

}
