package chapter08;

public class Day11_03_C extends Day11_03_A{

	//protected -> 같은 패키지 내에서는 public과 같음
	//다른 패키지에서는 private처럼 제한이 있음(상속 받으면 사용 가능)
	protected String field;
	
	//생성자
	public Day11_03_C() {
		super(); //A클래스 생성자
		this.field= "value";
		this.method();
	}

	public static void main(String[] args) {
		Day11_03_C c = new Day11_03_C();
		c.method();
	}
	
	
	
}//class



