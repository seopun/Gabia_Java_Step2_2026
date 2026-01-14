package chapter08;

public class Day11_03_B {

	public void method() {
		Day11_03_A a = new Day11_03_A();
		a.field = "value";
		a.method();
	}//method
	
	public static void main(String[] args) {
		Day11_03_B b = new Day11_03_B();
		b.method();
	}
	
	
	
}
