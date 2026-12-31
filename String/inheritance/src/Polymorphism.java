class Animals{
	void sound()
	{
		System.out.println("Animal makes sound");
	}
}

class Dogs extends Animals{
	void sound()
	{
		System.out.println("Dog is barking");
	}
}

class cats extends Animals{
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
		cats c=new cats();
		c.sound();
	}

}
