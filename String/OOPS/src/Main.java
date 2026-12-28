
 class car {

	// TODO Auto-generated method stub
	String color = "Red";
	int speed = 0;

	void accelerate() {
		speed = speed + 20;
	}

	void brake() {
		speed = 0;
	}

	void display() {
		System.out.println(color);
		System.out.println(speed);
	}
}

public class Main {
	public static void main(String args[]) {
		car c1=new car();
		c1.display();
		c1.accelerate();
		c1.display();
		c1.brake();
		c1.display();
	}
}
