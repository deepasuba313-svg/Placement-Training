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
public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dogs d=new Dogs()
				;
		d.sound();
	}

}
