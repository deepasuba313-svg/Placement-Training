
public class Stringimmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// String is immutable because concat creates a another new class but does not modifies the existing
		String s="Hello";
		s=s.concat(" world");
		System.out.println(s);
	}

}
