package chapter08;

public class Day11_02_Paprika extends Day11_02_Vegetable{

	private String color;
	private int price;
	private String name;
	
	//생성자
	
	//setter
	public void Set2(String a, int b, String c) {
		color=a;
		price=b;
		name=c;
	}
	public void Disp1() {
		System.out.println("-----Paprika-----");
		System.out.println("분류: "+sort);
		System.out.println("계절: "+season);
		
		
		// super.name 부모 클래스의 기본 생성자를 이용하여 선언
		System.out.println("이름: "+ super.name);
		//자식 클래스랑 부모 클래스에서 동일한 변수방을 사용할 경우, 자식 클래스에 있는 것이 우선된다.
		//만약에 부모 클래스에서 변수방을 끌고 오고 싶으면 super.를 덧붙여야 함.
		//자바 자체 자동완성 기능을 이용해서 오버로딩 생성자를 만들 때 super가 붙는 이유는 없으면 자바의 랭?에서 끌고 오기 때문.

		System.out.println();
	}
		public void Disp2() {
			System.out.println("-----Paprika-----");
			System.out.println("색깔: "+color);
			System.out.println("가격: "+price);
			System.out.println("이름: "+ name);
			
			System.out.println();
		
		
		
	}
	
	
	
	
}
